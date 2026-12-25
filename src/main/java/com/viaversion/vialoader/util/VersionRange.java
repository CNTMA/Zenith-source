package com.viaversion.vialoader.util;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class VersionRange {
   private final ProtocolVersion min;
   private final ProtocolVersion max;
   private final List<VersionRange> ranges;

   private VersionRange(ProtocolVersion var1, ProtocolVersion var2) {
      this.min = var1;
      this.max = var2;
      this.ranges = new ArrayList<>(3);
   }

   public static VersionRange andNewer(ProtocolVersion var0) {
      Objects.requireNonNull(var0, "Version cannot be null");
      return new VersionRange(var0, null);
   }

   public static VersionRange single(ProtocolVersion var0) {
      Objects.requireNonNull(var0, "Version cannot be null");
      return new VersionRange(var0, var0);
   }

   public static VersionRange andOlder(ProtocolVersion var0) {
      Objects.requireNonNull(var0, "Version cannot be null");
      return new VersionRange(null, var0);
   }

   public static VersionRange of(ProtocolVersion var0, ProtocolVersion var1) {
      Objects.requireNonNull(var0, "Min version cannot be null");
      Objects.requireNonNull(var1, "Max version cannot be null");
      if (var0.newerThan(var1)) {
         throw new IllegalArgumentException("Min version cannot be newer than max version");
      } else {
         return new VersionRange(var0, var1);
      }
   }

   public static VersionRange all() {
      return new VersionRange(null, null);
   }

   public VersionRange add(VersionRange var1) {
      this.ranges.add(var1);
      return this;
   }

   public boolean contains(ProtocolVersion var1) {
      Objects.requireNonNull(var1, "Version cannot be null");

      for (VersionRange var3 : this.ranges) {
         if (var3.contains(var1)) {
            return true;
         }
      }

      if (this.min == null && this.max == null) {
         return true;
      } else if (this.min == null) {
         return var1.olderThanOrEqualTo(this.max);
      } else {
         return this.max == null ? var1.newerThanOrEqualTo(this.min) : var1.newerThanOrEqualTo(this.min) && var1.olderThanOrEqualTo(this.max);
      }
   }

   public ProtocolVersion getMin() {
      return this.min;
   }

   public ProtocolVersion getMax() {
      return this.max;
   }

   @Override
   public String toString() {
      if (this.min == null && this.max == null) {
         return "*";
      }

      StringBuilder var1 = new StringBuilder();
      if (!this.ranges.isEmpty()) {
         for (VersionRange var3 : this.ranges) {
            var1.append(", ").append(var3.toString());
         }
      }

      if (this.min == null) {
         return "<= " + this.max.getName() + var1;
      } else if (this.max == null) {
         return ">= " + this.min.getName() + var1;
      } else {
         return Objects.equals(this.min, this.max) ? this.min.getName() : this.min.getName() + " - " + this.max.getName() + var1;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         VersionRange var2 = (VersionRange)var1;
         return this.min == var2.min && this.max == var2.max && Objects.equals(this.ranges, var2.ranges);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.min, this.max, this.ranges);
   }

   public static VersionRange fromString(String var0) {
      if ("*".equals(var0)) {
         return all();
      }

      if (var0.contains(",")) {
         String[] var1 = var0.split(", ");
         VersionRange var2 = null;

         for (String var6 : var1) {
            if (var2 == null) {
               var2 = parseSinglePart(var6);
            } else {
               var2.add(parseSinglePart(var6));
            }
         }

         return var2;
      } else {
         return parseSinglePart(var0);
      }
   }

   private static VersionRange parseSinglePart(String var0) {
      if (var0.startsWith("<= ")) {
         return andOlder(ProtocolVersion.getClosest(var0.substring(3)));
      } else if (var0.startsWith(">= ")) {
         return andNewer(ProtocolVersion.getClosest(var0.substring(3)));
      } else if (var0.contains(" - ")) {
         String[] var1 = var0.split(" - ");
         ProtocolVersion var2 = ProtocolVersion.getClosest(var1[0]);
         ProtocolVersion var3 = ProtocolVersion.getClosest(var1[1]);
         return of(var2, var3);
      } else {
         return single(ProtocolVersion.getClosest(var0));
      }
   }
}
