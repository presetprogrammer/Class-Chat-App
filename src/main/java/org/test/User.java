package org.test;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class User {
    private String key;
    private String username;

    public User(){

    }

    private static final String[] defaults = {
            "bird.jpg",
            "giratina.jpeg",
            "LoT.jpg",
            "PrimePhoton.jpg",
            "seviper.jpg",
            "slarpg.jpg",
            "typhlosion.jpg"
    };

    public static final String users = "users/";

    private static void buildUser(String username, String password) throws IOException {
        Path user = Path.of(users + username); // Create user directory
        if(Files.exists(user)) throw new IOException("buildUser already exists.");

        Path info = Paths.get(user.toString(), "/info.txt");
        Path history = Paths.get(user.toString(), "/history.txt");
        Path tempPFP; String tempPath = defaults[(int)(Math.random() * 6)]; tempPFP = Paths.get(user.toString(), tempPath);

        Files.createDirectory(user);
        Files.createFile(info);
        Files.createFile(history);
        Files.createFile(tempPFP);

        Files.writeString(info, "Username: " + username + "\nPassword: " + password, StandardOpenOption.APPEND);
        Files.writeString(info, "authKey:", StandardOpenOption.APPEND);
    }

    private static boolean isDefault(String username){
        String user = (users + username + "/");
        for(String img : defaults){
            if(Files.exists(Path.of(user + img))) return true;
        }
        return false;
    }

    /**
     * Updates user pfp. The image will be cropped if it is not square.
     * @param username {@link String} username of account.
     * @param filepath {@link String} Path of profile picture. File must be less than 2MB.
     * @return {@code int}: 0 if successful, 1 if file does not exist, 2 if there is an I/O problem, and 3 if the filesize is too large.
     */
    public static int addPFP(String username, String filepath) {
        Path pfp = Path.of(filepath);

        //Assert filesize is leq 2MB
        try {
            if (Files.size(pfp) > 2000000) return 3;
        }
        catch (IOException ioe){
            return 2;
        }

        String dest = users + username + "/" + pfp.getFileName().toString();
        if(Files.exists(pfp)){
            try {
                Path iconPath = Files.copy(pfp, Path.of(dest));
                BufferedImage icon = ImageIO.read(iconPath.toFile());
                int width = icon.getWidth();
                int height = icon.getHeight();
                if(width != height) {
                    int square = Math.min(width, height);
                    int x = (width - square) / 2;
                    int y = (height - square) / 2;

                    BufferedImage newIcon = icon.getSubimage(x, y, width, height);
                    String format = filepath.substring(filepath.lastIndexOf('.')+1);
                    try {
                        ImageIO.write(newIcon, format, iconPath.toFile());
                    }
                    catch(IOException ioe) {
                        ImageIO.write(newIcon, "jpg", iconPath.toFile());
                    }
                    finally {

                    }
                }
                return 0;
            }
            catch(IOException ioe) {
                return 2;
            }
        }
        else{
            return 1;
        }
    }

    /**
     * Creates user given a valid username and password. There is no forgot password function currently, so be sure to remember!
     * @param username {@link String} username. Duplicate usernames are not permitted.
     * @param password {@link String} password.
     * @return {@code int}: 0 if successful, 1 if username is taken, 2 if there was a problem with creating the file, and 3 if a field is empty.
     */
    public static int createUser(String username, String password) {
        if(!(username.isBlank()) && !(password.isBlank())) {
            File exist = new File(users + "username");
            if(exist.exists()) return 1;

            try {
                buildUser(username, password);
                return 0;
            }
            catch(IOException ioe){
                return 2;
            }
        }
        else return 3;
    }

    public static boolean authenticate(String user, String password){
        try(Scanner pass = new Scanner(new File("Users/" + user + "/info.txt"))){
            String storedPassword = pass.nextLine().split(": ")[1];
            return storedPassword.equals(password);
        } catch (IOException ioe) {
            return false;
        }
    }

    public static boolean addKey(String user, String pass) throws IOException {
        Path p = Path.of(users + user + "/info.txt");
        List<String> lines = Files.readAllLines(p);
        String passLine = lines.get(1);
        if(passLine.substring(passLine.indexOf(':') + 1).equals(pass)){
            lines.set(2, "authKey: " + KeyGen.generateKey(32));
        }
        Files.writeString(p, "", StandardOpenOption.TRUNCATE_EXISTING);
        for(String line: lines){
            Files.writeString(p, line, StandardOpenOption.APPEND);
        }
        return true;
    }

    public static boolean addKey(User user) throws IOException {
        user.key = KeyGen.generateKey(32);

        Path p = Path.of(users + user.getUsername() + "/info.txt");
        List<String> lines = Files.readAllLines(p);
        lines.set(2, "authKey: " + user.key);
        Files.writeString(p, "", StandardOpenOption.TRUNCATE_EXISTING);
        for(String line: lines){
            Files.writeString(p, line, StandardOpenOption.APPEND);
        }
        return true;
    }

    public static void clearKey(String user, String key) throws IOException{
        Path p = Path.of(users + user + "/info.txt");
        List<String> lines = Files.readAllLines(p);
        String keyLine = lines.get(2);
        if(keyLine.substring(keyLine.indexOf(':') + 1).equals(key)){
            lines.set(2, "authKey:");
        }
        Files.writeString(p, "", StandardOpenOption.TRUNCATE_EXISTING);
        for(String line: lines){
            Files.writeString(p, line, StandardOpenOption.APPEND);
        }
    }

    public static boolean validateKey(String user, String key) throws IOException{
        Path p = Path.of(users + user + "/info.txt");
        List<String> lines = Files.readAllLines(p);
        return key.equals(lines.get(2));
    }

    public String getUsername(){
        return username;
    }
}
