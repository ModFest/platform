package net.modfest.platform.pojo;

import lombok.With;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.List;

@With
public record EventData(@NonNull String id,
                        @NonNull String name,
                        @NonNull String subtitle,
                        @NonNull Phase phase,
                        @NonNull List<DateRange> dates,
                        @NonNull Images images,
                        @NonNull Colors colors,
                        @NonNull DiscordRoles discordRoles,
                        @NonNull String mod_loader,
                        @NonNull String minecraft_version,
                        @NonNull String modpack,
						@Nullable String discordWebhookUrl
) implements Data {
    public enum Type {
        MODFEST,
        BLANKETCON
    }

    public enum Phase {
        PLANNING(false, false, false),
        ANNOUNCED(true, false, false),
        MODDING(true, true, true),
        TESTING(false, false, true),
        BUILDING(false, false, true),
        SHOWCASE(false, false, false),
        COMPLETE(false, false, false);

        private final boolean registrations;
        private final boolean submissions;
        private final boolean updates;

        Phase(boolean registrations, boolean submissions, boolean updates) {
            this.registrations = registrations;
            this.submissions = submissions;
            this.updates = updates;
        }

        public boolean canRegister() {
            return registrations;
        }

        public boolean canSubmit() {
            return submissions;
        }

	    public boolean canUpdateSubmission() {
		    return updates;
	    }

		/**
		 * Determines if an event in this phase grants the participated role (for
		 * access to the #participant channel and the likes). At the moment, people
		 * are only eligible for that channel at the end of the event. So if they're
		 * participating in an event that's still ongoing they're not eligible for that
		 * channel. But if they participated in an event where this function returns true,
		 * they are eligible for the channel.
		 */
		public boolean grantsParticipatedRole() {
			return this == Phase.SHOWCASE || this == Phase.COMPLETE;
		}
    }

    public record Images(String full, String transparent, String wordmark, String background) {
    }

    public record Colors(String primary, String secondary) {
    }

    public record DiscordRoles(String participant, String award) {
    }

    public record DateRange(String name, String description, Phase phase, Instant start, Instant end) {
    }

	/**
	 * @return this without sensitive data
	 */
	public EventData filterSensitiveData() {
		return withDiscordWebhookUrl(null);
	}
}
