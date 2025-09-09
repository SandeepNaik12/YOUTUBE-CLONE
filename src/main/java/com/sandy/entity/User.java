package com.sandy.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="")
public class User {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int id;
		
		private String username;
		private String email;
		private String password;
		
		@OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
		private Channel channel;
		
		public User() {
			// TODO Auto-generated constructor stub
		}
		
		
		
		public User(int id, String username, String email, String password) {
			super();
			this.id = id;
			this.username = username;
			this.email = email;
			this.password = password;
		}


		
		
		
		public User(String username, String email, String password) {
			super();
			this.username = username;
			this.email = email;
			this.password = password;
		}



		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
		
		
		
		
		public Channel getChannel() {
			return channel;
		}



		public void setChannel(Channel channel) {
			this.channel = channel;
		}



		@Override
		public String toString() {
			return "User [id=" + id + ", name=" + username + ", email=" + email + ", password=" + password + "]";
		}
		
		
}
