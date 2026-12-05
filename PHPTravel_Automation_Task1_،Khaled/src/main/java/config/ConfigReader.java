package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads configuration from config.properties file
 * This class helps us get settings like URLs, credentials, etc.
 */
public class ConfigReader {
    private static Properties properties;

    // Static block - runs when class is loaded
    static {
        try {
            FileInputStream file = new FileInputStream("config.properties");
            properties = new Properties();
            properties.load(file);
        } catch (IOException e) {
            System.out.println("Error: Could not load config.properties file");
            e.printStackTrace();
        }
    }

    // Generic method to get any property
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    // Browser related
    public static String getBrowser() {
        return properties.getProperty("browser");
    }

    // URLs
    public static String getURL() {
        return properties.getProperty("url");
    }

    public static String getDemoURL() {
        return properties.getProperty("demoUrl");
    }

    // Role-specific login URLs
    public static String getCustomerLoginUrl() {
        return properties.getProperty("customerLoginUrl");
    }

    public static String getAdminLoginUrl() {
        return properties.getProperty("adminLoginUrl");
    }

    public static String getAgentLoginUrl() {
        return properties.getProperty("agentLoginUrl");
    }

    public static String getSupplierLoginUrl() {
        return properties.getProperty("supplierLoginUrl");
    }

    // Wait times
    public static int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicitWait"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicitWait"));
    }

    // Admin credentials
    public static String getAdminEmail() {
        return properties.getProperty("admin.email");
    }

    public static String getAdminPassword() {
        return properties.getProperty("admin.password");
    }

    // Customer credentials
    public static String getCustomerEmail() {
        return properties.getProperty("customer.email");
    }

    public static String getCustomerPassword() {
        return properties.getProperty("customer.password");
    }

    // Agent credentials
    public static String getAgentEmail() {
        return properties.getProperty("agent.email");
    }

    public static String getAgentPassword() {
        return properties.getProperty("agent.password");
    }

    // Supplier credentials
    public static String getSupplierEmail() {
        return properties.getProperty("supplier.email");
    }

    public static String getSupplierPassword() {
        return properties.getProperty("supplier.password");
    }

    // Demo form data
    public static String getDemoFirstName() {
        return properties.getProperty("demo.firstName");
    }

    public static String getDemoLastName() {
        return properties.getProperty("demo.lastName");
    }

    public static String getDemoBusinessName() {
        return properties.getProperty("demo.businessName");
    }

    public static String getDemoEmail() {
        return properties.getProperty("demo.email");
    }
}
