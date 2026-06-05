package org.example;

public class Message {
  public String process(String message, String key, Mode mode) {
    StringBuilder encryptedMessage = new StringBuilder();
    int operation = mode == Mode.ENCRYPT ? 1 : -1;

    int keyIndex = 0;

    for (int i = 0; i < message.length(); i++) {
      encryptedMessage.append((char) ((message.charAt(i) + key.charAt(keyIndex) * operation)));
      keyIndex = (keyIndex + 1) % key.length();
    }

    return encryptedMessage.toString();
  }
}
