package com.weather.dto;

public class JwtResponse {
    private String token, type = "Bearer", username, email, role;
    private Long id;

    public JwtResponse() {}
    public JwtResponse(String token, Long id, String username, String email, String role) {
        this.token=token; this.id=id; this.username=username; this.email=email; this.role=role;
    }

    public String getToken() { return token; } public void setToken(String v) { this.token=v; }
    public String getType() { return type; }
    public Long getId() { return id; } public void setId(Long v) { this.id=v; }
    public String getUsername() { return username; } public void setUsername(String v) { this.username=v; }
    public String getEmail() { return email; } public void setEmail(String v) { this.email=v; }
    public String getRole() { return role; } public void setRole(String v) { this.role=v; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final JwtResponse r = new JwtResponse();
        public Builder token(String v) { r.token=v; return this; }
        public Builder type(String v) { r.type=v; return this; }
        public Builder id(Long v) { r.id=v; return this; }
        public Builder username(String v) { r.username=v; return this; }
        public Builder email(String v) { r.email=v; return this; }
        public Builder role(String v) { r.role=v; return this; }
        public JwtResponse build() { return r; }
    }
}
