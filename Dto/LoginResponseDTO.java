package com.example.MovieBookingApplication.Dto;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class LoginResponseDTO {

   private String jwtToken;

   private String username;
   private Set<String >roles;

   public String getJwtToken() {
      return jwtToken;
   }

   public LoginResponseDTO() {

   }
   public LoginResponseDTO(String jwtToken, String username, Set<String> roles) {
      this.jwtToken = jwtToken;
      this.username = username;
      this.roles = roles;
   }

   public void setJwtToken(String jwtToken) {
      this.jwtToken = jwtToken;
   }

   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public Set<String> getRoles() {
      return roles;
   }

   public void setRoles(Set<String> roles) {
      this.roles = roles;
   }
}
