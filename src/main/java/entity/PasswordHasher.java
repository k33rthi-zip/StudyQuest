package entity;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Hashes passwords with a random salt and checks passwords against stored hashes.
 */
public final class PasswordHasher {

  private static final int SALT_LENGTH = 16;
  private static final int ITERATIONS = 600000;
  private static final int KEY_LENGTH = 256;

  private static final SecureRandom RANDOM =
      new SecureRandom();

  private PasswordHasher() {
  }

  /**
   * Hashes a password with a new random salt.
   *
   * @param password the password to hash
   * @return the salt and hash, Base64 encoded and separated by a colon
   * @throws IllegalArgumentException if the password is null
   */
  public static String hashPassword(String password) {
    if (password == null) {
      throw new IllegalArgumentException(
          "Password cannot be null.");
    }

    byte[] salt = new byte[SALT_LENGTH];
    RANDOM.nextBytes(salt);

    byte[] hash = generateHash(password, salt);

    return Base64.getEncoder().encodeToString(salt)
        + ":"
        + Base64.getEncoder().encodeToString(hash);
  }

  /**
   * Checks a password against a stored salt and hash.
   *
   * @param password   the password to check
   * @param storedHash the stored value produced by {@link #hashPassword(String)}
   * @return true if the password matches, false otherwise
   */
  public static boolean verifyPassword(
      String password, String storedHash) {

    if (password == null || storedHash == null) {
      return false;
    }

    String[] parts = storedHash.split(":", -1);

    if (parts.length != 2) {
      return false;
    }

    try {
      byte[] salt =
          Base64.getDecoder().decode(parts[0]);

      byte[] expectedHash =
          Base64.getDecoder().decode(parts[1]);

      if (salt.length != SALT_LENGTH
          || expectedHash.length != KEY_LENGTH / 8) {
        return false;
      }

      byte[] actualHash = generateHash(password, salt);

      return MessageDigest.isEqual(
          expectedHash, actualHash);

    } catch (IllegalArgumentException exception) {
      return false;
    }
  }

  private static byte[] generateHash(
      String password, byte[] salt) {

    PBEKeySpec spec = new PBEKeySpec(
        password.toCharArray(),
        salt,
        ITERATIONS,
        KEY_LENGTH);

    try {
      SecretKeyFactory factory =
          SecretKeyFactory.getInstance(
              "PBKDF2WithHmacSHA256");

      return factory.generateSecret(spec).getEncoded();

    } catch (GeneralSecurityException exception) {
      throw new IllegalStateException(
          "Unable to hash password.", exception);
    } finally {
      spec.clearPassword();
    }
  }
}