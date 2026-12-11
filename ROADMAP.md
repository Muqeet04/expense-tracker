# Prioritized roadmap

The current build is an early personal MVP, not the full feature set. Implement and verify these before treating it as a complete finance app:

1. Transaction editing/deletion, categories, tags, notes, robust alert review decisions, and searchable/filterable history.
2. Source-agnostic duplicate matching using explicit bank reference IDs, plus reviewed fallback behavior when IDs are absent. Same amount alone must never collapse transactions.
3. Date-range and monthly summaries, account balances/transfers, category summaries and charts.
4. Budgets, recurring bills/reminders, and savings goals.
5. CSV import/export and opt-in local backup/restore, with careful redaction and restore validation.
6. Material 3 visual polish, dark theme, font scaling and screen-reader checks; biometric lock only after device/API validation.

SMS and notification permissions must remain optional. Keep parsing local and never add payment initiation, credential collection, internet access, or cloud sync.
