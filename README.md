# java-tcp-socket-basics  
Emulates TCP server to client socket communication  
CSC 138 Project 0  
  
I implemented EchoClient.java and EchoServer.java, the rest of the files were provided by the project scaffolding.  
This project introduces TCP socket programming through three client-server applications: DateServer sends the current date and time to DateClient, CLChatServer and CLChatClient establish a connection using a handshake and support turn-based messaging with quit commands, and EchoServer and EchoClient exchange messages while the server sends each message back with an [ECHO] prefix. Together, the files demonstrate server sockets, client connections, ports, input/output streams, message protocols, connection management, and basic error handling.  
  
__Stage A · Start the server__  
**Terminal 1**  
`$ javac EchoServer.java EchoClient.java`  
`$ java EchoServer 8080`  
> Server listening on port 8080...

__Stage B · Test the server independently__  
**Terminal 2 (Linux/macOS)**  
`$ nc localhost 8080`  
> Hello Network  
> [ECHO]: Hello Network  
> second line  
> [ECHO]: second line  
exit  
  
__Stage C · Test your client__  
**Terminal 2**  
`$ java EchoClient localhost 8080`  
> Connected to server at localhost:8080  
> Enter text: Java sockets work  
> [ECHO]: Java sockets work  
> Enter text: exit  

__Terminal 1 should show output similar to:__  
> Connection established from 127.0.0.1:53142  
> Received: "Hello Network"  
> Received: "second line"  
> Received: "exit"  
> Connection closed.
