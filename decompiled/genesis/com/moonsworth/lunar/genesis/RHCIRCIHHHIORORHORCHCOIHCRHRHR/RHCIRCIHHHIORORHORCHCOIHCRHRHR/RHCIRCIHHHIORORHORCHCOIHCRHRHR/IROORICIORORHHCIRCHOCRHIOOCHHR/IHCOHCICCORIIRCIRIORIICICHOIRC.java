package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotMock;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.Nullable;

@DoNotMock("Use ImmutableTypeToInstanceMap or MutableTypeToInstanceMap")
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public interface IHCOHCICCORIIRCIRIORIICICHOIRC<B> extends Map<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<? extends B>, B> {
   @Nullable
   <T extends B> T getInstance(Class<T> var1);

   @Nullable
   <T extends B> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> var1);

   @CanIgnoreReturnValue
   @Nullable
   <T extends B> T putInstance(Class<T> var1, @Nullable T var2);

   @CanIgnoreReturnValue
   @Nullable
   <T extends B> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI<T> var1, @Nullable T var2);
}
