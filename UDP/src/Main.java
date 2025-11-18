import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try{
            Scanner sc = new Scanner(System.in);
            DatagramSocket socket = new DatagramSocket(9000);
            byte[] receiveBuffer = new byte[1024];
            DatagramPacket packet = new DatagramPacket(receiveBuffer, receiveBuffer.length);

            List<String> data = Arrays.asList("Message 1: Loses", "Message 2: His", "Message 3: Mind");

            while (true){
                socket.receive(packet);
                String msg = new String(packet.getData(), 0, packet.getLength());
                System.out.println(msg);

                int clientPort = packet.getPort();
                InetAddress clientAddress = packet.getAddress();

                String text = sc.next();

                if (text.equals("quit")){
                    break;
                }

                byte[] buffer = text.getBytes();
                DatagramPacket response = new DatagramPacket(buffer, buffer.length, clientAddress, clientPort);
                socket.send(response);
            }
            socket.close();

        } catch (IOException e){
            e.getStackTrace();
        }
    }
}