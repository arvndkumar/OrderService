package com.ecommerce.orderservice.util;

import com.ecommerce.orderservice.dto.UserMeResponse;

public interface ApplicationCommons {
    UserMeResponse validateTokenAndGetUser(String bearer);

}
