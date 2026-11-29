package io.sentry;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SentryValues<T> {
   private final List<T> values;

   SentryValues(@Nullable List<T> var1) {
      if (var1 == null) {
         var1 = new ArrayList(0);
      }

      this.values = new ArrayList<>((Collection<? extends T>)var1);
   }

   @NotNull
   public List<T> getValues() {
      return this.values;
   }

   public static final class JsonKeys {
      public static final String VALUES = "values";
   }
}
