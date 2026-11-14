/*
 * Copyright (c) 2023-2026 Open Shop Channel
 *
 * This program is free software: you can redistribute it and/or modify it under the
 * terms of the GNU General Public License as published by the Free Software
 * Foundation, either version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY
 * WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License along with this
 * program. If not, see <https://www.gnu.org/licenses/>.
 */

package org.oscwii.repositorymanager.model.app;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.Nullable;
import tools.jackson.databind.PropertyNamingStrategies;
import tools.jackson.databind.annotation.JsonNaming;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)
public record OSCMeta(String name, String author, String[] authors, String category,
                      String authorContact, String[] contributors, List<String> supportedPlatforms,
                      List<String> peripherals, String version, EnumSet<Flag> flags, Notices notices,
                      Source source, List<Treatment> treatments)
{
    public record Source(String type, Format format, String url, String file,
                         String userAgent, Set<String> additionalFiles, boolean update)
    {
        public enum Format
        {
            @SerializedName("7z")
            SEVEN_ZIP("7z"),
            @SerializedName("zip")
            ZIP      ("zip"),
            @SerializedName("bztar")
            BZTAR    ("tar.bz2", "tbz2"),
            @SerializedName("gztar")
            GZTAR    ("tar.gz", "tgz"),
            @SerializedName("tar")
            TAR      ("tar"),
            @SerializedName("xztar")
            XZTAR    ("tar.xz", "txz"),
            @SerializedName("rar")
            RAR      ("rar");

            private final String[] extensions;

            Format(String... extensions)
            {
                this.extensions = extensions;
            }

            @Nullable
            public static Format fromExtension(String extension)
            {
                for(Format format : values())
                {
                    for(String ext : format.extensions)
                    {
                        if(ext.equals(extension))
                            return format;
                    }
                }

                return null;
            }
        }
    }

    public record Treatment(@SerializedName("treatment") String id, String[] arguments)
    {
        @Override
        public String toString()
        {
            return "Treatment{" +
                    "id='" + id + '\'' +
                    ", arguments=" + Arrays.toString(arguments) +
                    '}';
        }
    }

    public enum Flag
    {
        @SerializedName("deprecated")
        DEPRECATED,
        @SerializedName("writes_to_nand")
        WRITES_TO_NAND,
        @SerializedName("ai_assisted")
        AI_ASSISTED
    }

    public record Notices(@SerializedName("ai_statement") String aiStatement) {}

    @Override
    public String toString()
    {
        return "OSCMeta{" +
                "name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", authors=" + Arrays.toString(authors) +
                ", category='" + category + '\'' +
                ", authorContact='" + authorContact + '\'' +
                ", contributors=" + Arrays.toString(contributors) +
                ", supportedPlatforms=" + supportedPlatforms +
                ", peripherals=" + peripherals +
                ", version='" + version + '\'' +
                ", flags=" + flags +
                ", source=" + source +
                ", treatments=" + treatments +
                '}';
    }
}
