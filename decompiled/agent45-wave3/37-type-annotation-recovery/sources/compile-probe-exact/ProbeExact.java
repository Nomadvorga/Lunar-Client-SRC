import org.jetbrains.annotations.Nullable;
class ProbeExact {
  @Nullable String f;
  @Nullable String g() { return null; }
  void p(@Nullable String x) {}
  public @Nullable String q() { return null; }
}
