package homework.h13;

// https://leetcode.com/problems/first-bad-version/
public class VersionControl {
  private final int bad;

  public VersionControl(int bad) {
    this.bad = bad;
  }

  boolean isBadVersion(int version) {
    return version >= bad;
  }
}
