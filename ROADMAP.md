# Prioritized roadmap

The current build is a local-first personal MVP. Implement and verify these next:

1. Improve the alert review inbox with accept/edit/reject actions and transaction reference extraction; the current parser places transaction-shaped ambiguous alerts in review.
2. Add date-range summaries, accounts and transfers, category totals/charts, recurring bills/reminders, and savings goals.
3. Add CSV import/export and opt-in local backup/restore, with careful redaction and restore validation.
4. Replace the basic native layout with a polished Material 3 interface; verify screen-reader behavior and adaptive font sizes on devices. Add biometric lock only after device/API validation.

Already working: manual transactions, editing and deleting individual entries, categories and notes, search, all-time income/expense/net totals, current-month budget tracking, notification/SMS source controls, and local record deletion. The UI follows system light/dark mode and Android font scaling.

SMS and notification permissions must remain optional. Keep parsing local and never add payment initiation, credential collection, internet access, or cloud sync.
