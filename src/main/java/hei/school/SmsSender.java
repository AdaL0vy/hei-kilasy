package hei.school;


public interface SmsSender {
    void send(String phoneNumber, String message);
}