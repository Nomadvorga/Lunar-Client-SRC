package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends Writer {
   private final Appendable RIOOHICOHCCHIIRCRROIOOCOCRCCRO;
   private boolean closed;

   RHCIRCIHHHIORORHORCHCOIHCRHRHR(Appendable var1) {
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   @Override
   public void write(char[] var1, int var2, int var3) {
      this.checkNotClosed();
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO.append(new String(var1, var2, var3));
   }

   @Override
   public void write(int var1) {
      this.checkNotClosed();
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO.append((char)var1);
   }

   @Override
   public void write(@Nullable String var1) {
      this.checkNotClosed();
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO.append(var1);
   }

   @Override
   public void write(@Nullable String var1, int var2, int var3) {
      this.checkNotClosed();
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO.append(var1, var2, var2 + var3);
   }

   @Override
   public void flush() {
      this.checkNotClosed();
      if (this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO instanceof Flushable) {
         ((Flushable)this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO).flush();
      }
   }

   @Override
   public void close() {
      this.closed = true;
      if (this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO instanceof Closeable) {
         ((Closeable)this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO).close();
      }
   }

   @Override
   public Writer append(char var1) {
      this.checkNotClosed();
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO.append(var1);
      return this;
   }

   @Override
   public Writer append(@Nullable CharSequence var1) {
      this.checkNotClosed();
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO.append(var1);
      return this;
   }

   @Override
   public Writer append(@Nullable CharSequence var1, int var2, int var3) {
      this.checkNotClosed();
      this.RIOOHICOHCCHIIRCRROIOOCOCRCCRO.append(var1, var2, var3);
      return this;
   }

   private void checkNotClosed() {
      if (this.closed) {
         throw new IOException("Cannot write to a closed writer.");
      }
   }
}
