package com.interviewdemo.masterservice.response;

public class OrderResponse {
	private int id;
    private String productName;
    private int userId;
    private UserResponse userDetails;
    

	public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}
	
	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public UserResponse getUserDetails() {
		return userDetails;
	}

	public void setUserDetails(UserResponse userDetails) {
		this.userDetails = userDetails;
	}

    

}
