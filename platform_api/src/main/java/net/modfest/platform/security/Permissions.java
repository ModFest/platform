package net.modfest.platform.security;

public class Permissions {
	/**
	 * Permissions for controlling the platform itself, rather than any data on platform
	 */
	public static class Meta {
		/**
		 * The ability to invalidate caches and reload data. Shouldn't be
		 * destructive but might be resource intensive
		 */
		public static final String RELOAD = "meta.reload";
	}

	public static class Users {
		public static final String LIST_ALL = "users.list";
		/**
		 * Allows the user to view other's their minecraft account information
		 */
		public static final String VIEW_MINECRAFT = "users.view_mc";
		/**
		 * Allows the user to view other's their discord account information
		 */
		public static final String VIEW_DISCORD = "users.view_discord";
		/**
		 * Allows the user to edit all other users their data
		 */
		public static final String EDIT_OTHERS = "users.edit_others";
		/**
		 * Allows editing data that's not normally editable.
		 * Someone who has this permission would be able to arbitrarily
		 * overwrite their own userdata. This should only be trusted to
		 * people who already have the highest role available.
		 */
		public static final String FORCE_EDIT = "users.force_edit";
		/**
		 * Permission to create new users
		 */
		public static final String CREATE = "users.create";
	}

	public static class Event {
		/**
		 * Allows the user to bypass restrictions on if an event allows (de)registrations or not
		 */
		public static final String BYPASS_REGISTRATIONS = "event.register.bypass";
		/**
		 * Allows the user to (de)register people other than themselves
		 */
		public static final String REGISTER_OTHERS = "event.register.others";
		/**
		 * Allows the user to (de)submit to any events which are accepting submissions
		 */
		public static final String SUBMIT = "event.submit";
		/**
		 * Allows the user to bypass restrictions on if an event allows (de)submissions or not
		 */
		public static final String SUBMIT_BYPASS = "event.submit.bypass";
		/**
		 * Allows the user to (de)submit for other people
		 */
		public static final String SUBMIT_OTHER = "event.submit.others";
		/**
		 * Allows the user to edit other people's submissions
		 */
		public static final String EDIT_OTHER_SUBMISSION = "submission.edit.others";
		/**
		 * Allows the user to edit what the current event is set to
		 */
		public static final String EDIT_CURRENT = "event.current.edit";
		/**
		 * Allows the user to bypass phase restrictions on editing submissions
		 */
		public static final String EDIT_PHASE_BYPASS = "submission.edit.phase.bypass";
		/**
		 * Allows the user to add, edit, or remove things from the event's schedule
		 */
		public static final String EDIT_SCHEDULE = "event.schedule.edit";
		/**
		 * Allows managing the tokens used by the event's minecraft server
		 */
		public static final String MANAGE_TOKENS = "event.tokens";
		/**
		 * Allows the user to edit miscellaneous event data and create new events.
		 */
		public static final String EDIT = "event.edit";
	}
}
