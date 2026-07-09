package com.skydevelops.baksokalijogo.constant;

public class MessageConstants {
    private MessageConstants() {
        throw new IllegalStateException("Utility class");
    }

    public static final String SUCCESS = "Success";
    public static final String VALIDATION_FAILED = "Validation failed";
    public static final String RESOURCE_NOT_FOUND = "Resource not found";
    public static final String INTERNAL_SERVER_ERROR = "Internal server error";

    public static final String NAME_REQUIRED = "Name is required";
    public static final String PRICE_REQUIRED = "Price is required";
    public static final String PRICE_POSITIVE = "Price must be zero or positive";
    public static final String CATEGORY_ID_REQUIRED = "Category ID is required";
    
    // Auth
    public static final String EMAIL_REQUIRED = "Email is required";
    public static final String EMAIL_INVALID = "Email is invalid";
    public static final String PASSWORD_REQUIRED = "Password is required";
    public static final String FIRST_NAME_REQUIRED = "First name is required";
    public static final String LAST_NAME_REQUIRED = "Last name is required";
    public static final String ROLE_REQUIRED = "Role is required";

    // Table
    public static final String TABLE_NUMBER_REQUIRED = "Table number is required";
    public static final String SEAT_CAPACITY_REQUIRED = "Seat capacity is required";
    public static final String SEAT_CAPACITY_POSITIVE = "Seat capacity must be positive";

    // Supplier
    public static final String PHONE_REQUIRED = "Phone is required";
    public static final String ADDRESS_REQUIRED = "Address is required";
    
    // Inventory
    public static final String PRODUCT_ID_REQUIRED = "Product ID is required";
    public static final String QUANTITY_REQUIRED = "Quantity is required";
    public static final String QUANTITY_POSITIVE = "Quantity must be positive";
    public static final String MIN_STOCK_LEVEL_REQUIRED = "Minimum stock level is required";
    public static final String MIN_STOCK_LEVEL_POSITIVE = "Minimum stock level must be zero or positive";

    // Order
    public static final String ORDER_ITEMS_REQUIRED = "Order items are required";
    public static final String STATUS_REQUIRED = "Status is required";

    // Payment
    public static final String ORDER_ID_REQUIRED = "Order ID is required";
    public static final String AMOUNT_REQUIRED = "Amount is required";
    public static final String AMOUNT_POSITIVE = "Amount must be positive";
    public static final String PAYMENT_METHOD_REQUIRED = "Payment method is required";
}
