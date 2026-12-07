import java.util.Base64;

public class EncodeDecode {

    public static void main(String[] args) {
        //string encode
        String original = "Hello World";
        String encoded = Base64.getEncoder().encodeToString(original.getBytes());
        System.out.println("Original: " + original);
        System.out.println("Encoded: " + encoded);
        //decode
        String decoded = new String(Base64.getDecoder().decode(encoded));
        System.out.println("Decoded: " + decoded);

        //url encode
        String urlOriginal = "https://www.tpointtech.com/java-base64-encode-decode";
        String urlEncoded = Base64.getUrlEncoder().encodeToString(urlOriginal.getBytes());
        System.out.println("URL Original: " + urlOriginal);
        System.out.println("Encoded URL: " + urlEncoded);

        //url decode
        String urlDecoded = new String(Base64.getUrlDecoder().decode(urlEncoded));
        System.out.println("Decoded URL: " + urlDecoded);
    }
}

/*
output:
Original: Hello World
Encoded: SGVsbG8gV29ybGQ=
Decoded: Hello World
URL Original: https://www.tpointtech.com/java-base64-encode-decode
Encoded URL: aHR0cHM6Ly93d3cudHBvaW50dGVjaC5jb20vamF2YS1iYXNlNjQtZW5jb2RlLWRlY29kZQ==
Decoded URL: https://www.tpointtech.com/java-base64-encode-decode
 */
