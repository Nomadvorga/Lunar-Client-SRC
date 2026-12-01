import org.jetbrains.annotations.Nullable;
class Probe {
  @Nullable String f;
  @Nullable String g() { return null; }
  String @Nullable [] h;
  void p(@Nullable String x) {}
  public @Nullable String q() { return null; }
}
