package project.weye;

public final class Session {
   public static String getUsername() {
      return System.getProperty("zenith.offline.username", "Player");
   }

   public static String getRole() {
      return "User";
   }

   public static String getExpirationDate() {
      return "2099-12-31";
   }

   public static String getUid() {
      return "0";
   }

   public static void loadWEye() {
   }
}
