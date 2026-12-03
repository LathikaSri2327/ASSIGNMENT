package com.example.urlshortener.service;
import com.example.urlshortener.dto.*;
import com.example.urlshortener.entity.*;
import com.example.urlshortener.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.*;
@Service
public class UrlService {
 private final ShortUrlRepository urls; private final UserRepository users;
 public UrlService(ShortUrlRepository urls,UserRepository users){this.urls=urls;this.users=users;}
 public UrlResponse create(UrlRequest r,String username){
  validateUrl(r.originalUrl()); User owner=getUser(username);
  ShortUrl u=new ShortUrl();u.setOriginalUrl(r.originalUrl());u.setShortCode(newCode());u.setUser(owner);
  return response(urls.save(u));
 }
 public List<UrlResponse> all(String username){
  User owner=getUser(username);return urls.findAllByUserIdOrderByCreatedAtDesc(owner.getId()).stream().map(this::response).toList();
 }
 public UrlResponse one(Long id,String username){User owner=getUser(username);return response(owned(id,owner.getId()));}
 public UrlResponse update(Long id,UrlRequest r,String username){
  validateUrl(r.originalUrl());User owner=getUser(username);ShortUrl u=owned(id,owner.getId());
  u.setOriginalUrl(r.originalUrl());return response(urls.save(u));
 }
 public void delete(Long id,String username){User owner=getUser(username);urls.delete(owned(id,owner.getId()));}
 public String original(String code){return urls.findByShortCode(code).orElseThrow(()->new NoSuchElementException("Short URL not found")).getOriginalUrl();}
 private ShortUrl owned(Long id,Long userId){return urls.findByIdAndUserId(id,userId).orElseThrow(()->new NoSuchElementException("URL not found"));}
 private User getUser(String username){return users.findByUsername(username).orElseThrow(()->new NoSuchElementException("User not found"));}
 private String newCode(){
  String code; do{code=UUID.randomUUID().toString().replace("-","").substring(0,8);}while(urls.existsByShortCode(code));return code;
 }
 private UrlResponse response(ShortUrl u){
  String base=ServletUriComponentsBuilder.fromCurrentContextPath().build().toUriString();
  return new UrlResponse(u.getId(),u.getOriginalUrl(),base+"/"+u.getShortCode(),u.getShortCode(),u.getCreatedAt());
 }
 private void validateUrl(String value){
  try{
   URI uri=URI.create(value);String scheme=uri.getScheme();
   if(scheme==null||!(scheme.equalsIgnoreCase("http")||scheme.equalsIgnoreCase("https"))||uri.getHost()==null)
    throw new IllegalArgumentException();
  }catch(IllegalArgumentException ex){throw new IllegalArgumentException("Enter a valid HTTP or HTTPS URL");}
 }
}
