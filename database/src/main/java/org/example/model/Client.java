package org.example.model;

public class Client {
    private int clientId;
    private String clientFirstName;
    private String clientLastName;
    private String clientMail;
    private String clientPassword;
    private String clientAddress;
    private int clientPoints;

    public Client() {
    }

    public Client(int clientId, String clientFirstName, String clientLastName, String clientMail, String clientPassword, String clientAddress, int clientPoints) {
        this.clientId = clientId;
        this.clientFirstName = clientFirstName;
        this.clientLastName = clientLastName;
        this.clientMail = clientMail;
        this.clientPassword = clientPassword;
        this.clientAddress = clientAddress;
        this.clientPoints = clientPoints;
    }

    public int getClientId() {
        return this.clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getClientFirstName() {
        return this.clientFirstName;
    }

    public void setClientFirstName(String clientFirstName) {
        this.clientFirstName = clientFirstName;
    }

    public String getClientLastName() {
        return this.clientLastName;
    }

    public void setClientLastName(String clientLastName) {
        this.clientLastName = clientLastName;
    }

    public String getClientMail() {
        return this.clientMail;
    }

    public void setClientMail(String clientMail) {
        this.clientMail = clientMail;
    }

    public String getClientPassword() {
        return this.clientPassword;
    }

    public void setClientPassword(String clientPassword) {
        this.clientPassword = clientPassword;
    }

    public String getClientAddress() {
        return this.clientAddress;
    }

    public void setClientAddress(String clientAddress) {
        this.clientAddress = clientAddress;
    }

    public int getClientPoints() {
        return this.clientPoints;
    }

    public void setClientPoints(int clientPoints) {
        this.clientPoints = clientPoints;
    }

    public String toString() {
        return "Client{clientId=" + this.clientId + ", clientFirstName='" + this.clientFirstName + "', clientLastName='" + this.clientLastName + "', clientMail='" + this.clientMail + "', clientPassword='" + this.clientPassword + "', clientAdress='" + this.clientAddress + "', clientPoints=" + this.clientPoints + "}";
    }
}
