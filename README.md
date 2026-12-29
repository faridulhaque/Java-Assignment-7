
### **1. ChatServer.java**

In `ChatServer`, we started by creating a `ServerSocket` on port 5000 to listen for incoming client connections. We used a `while` loop to accept multiple clients and assigned each client a unique ID using `AtomicInteger`. We used `ConcurrentHashMap` to maintain a list of connected clients. Each client is handled by a separate thread using the `ClientHandler` class, allowing multiple users to communicate simultaneously. We also implemented a broadcasting method to send messages to all connected clients. Finally, we added connection management to remove disconnected clients and notify other users when someone joins or leaves.

### **2. ChatClient.java**

In `ChatClient`, we created a socket connection to the server using its IP address and port number. We used `PrintWriter` to send messages to the server and `BufferedReader` to receive messages from it. To allow users to send and receive messages at the same time, we created a separate thread for receiving messages. We also used `Scanner` to accept messages from the keyboard. Users can continue chatting until they type `exit` to leave the application.