# Reference
## accounts
<details><summary><code>client.accounts.listAccountMembers() -> ListAccountMembersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().listAccountMembers(
    ListAccountMembersRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .q("q")
        .role(AccountMemberRole.ADMIN)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search filter
    
</dd>
</dl>

<dl>
<dd>

**role:** `Optional<AccountMemberRole>` — Filter by member role
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.getAccountMember(accountMemberId) -> GetAccountMemberResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().getAccountMember("account_member_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**accountMemberId:** `String` — account_member_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.countAccountMembers() -> CountAccountMembersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().countAccountMembers(
    CountAccountMembersRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .q("q")
        .role(AccountMemberRole.ADMIN)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search filter
    
</dd>
</dl>

<dl>
<dd>

**role:** `Optional<AccountMemberRole>` — Filter by member role
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.listApiKeys() -> ListApiKeysResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().listApiKeys(
    ListApiKeysRequest
        .builder()
        .requireEnvironment(true)
        .environmentId("environment_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**environmentId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**requireEnvironment:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.getApiKey(apiKeyId) -> GetApiKeyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().getApiKey("api_key_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**apiKeyId:** `String` — api_key_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.countApiKeys() -> CountApiKeysResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().countApiKeys(
    CountApiKeysRequest
        .builder()
        .requireEnvironment(true)
        .environmentId("environment_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**environmentId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**requireEnvironment:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.listAuditLogs() -> ListAuditLogsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().listAuditLogs(
    ListAuditLogsRequest
        .builder()
        .actorType(ActorType.API_KEY)
        .companyId("company_id")
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .endUserId("end_user_id")
        .environmentId("environment_id")
        .q("q")
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**actorType:** `Optional<ActorType>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**endUserId:** `Optional<String>` — Only entries made with a temporary access token issued for this user
    
</dd>
</dl>

<dl>
<dd>

**environmentId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.getAuditLog(auditLogId) -> GetAuditLogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().getAuditLog("audit_log_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**auditLogId:** `String` — audit_log_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.countAuditLogs() -> CountAuditLogsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().countAuditLogs(
    CountAuditLogsRequest
        .builder()
        .actorType(ActorType.API_KEY)
        .companyId("company_id")
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .endUserId("end_user_id")
        .environmentId("environment_id")
        .q("q")
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**actorType:** `Optional<ActorType>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**endUserId:** `Optional<String>` — Only entries made with a temporary access token issued for this user
    
</dd>
</dl>

<dl>
<dd>

**environmentId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.listEnvironments() -> ListEnvironmentsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().listEnvironments(
    ListEnvironmentsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.getEnvironment(environmentId) -> GetEnvironmentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().getEnvironment("environment_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**environmentId:** `String` — environment_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.getOnboardingState() -> GetOnboardingStateResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().getOnboardingState();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.updateOnboardingState(request) -> UpdateOnboardingStateResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().updateOnboardingState(
    UpdateOnboardingStateRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**country:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**dismissed:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**path:** `Optional<OnboardingPath>` 
    
</dd>
</dl>

<dl>
<dd>

**pricingPageUrl:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**track:** `Optional<OnboardingTrack>` 
    
</dd>
</dl>

<dl>
<dd>

**websiteUrl:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.quickstart() -> QuickstartResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().quickstart();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.accounts.getWhoAmI() -> GetWhoAmIResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accounts().getWhoAmI();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## billing
<details><summary><code>client.billing.listCoupons() -> ListCouponsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listCoupons(
    ListCouponsRequest
        .builder()
        .isActive(true)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**isActive:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertBillingCoupon(request) -> UpsertBillingCouponResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertBillingCoupon(
    CreateCouponRequestBody
        .builder()
        .amountOff(1000000L)
        .duration("duration")
        .durationInMonths(1000000L)
        .externalId("external_id")
        .maxRedemptions(1000000L)
        .name("name")
        .percentOff(1.1)
        .timesRedeemed(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**amountOff:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` 
    
</dd>
</dl>

<dl>
<dd>

**duration:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**durationInMonths:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**externalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**maxRedemptions:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**percentOff:** `Double` 
    
</dd>
</dl>

<dl>
<dd>

**timesRedeemed:** `Long` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.deleteBillingCoupon(billingId) -> DeleteBillingCouponResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().deleteBillingCoupon("billing_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingId:** `String` — billing_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.deleteBillingCustomer(billingId) -> DeleteBillingCustomerResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().deleteBillingCustomer("billing_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingId:** `String` — billing_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertBillingCustomer(request) -> UpsertBillingCustomerResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertBillingCustomer(
    CreateBillingCustomerRequestBody
        .builder()
        .email("email")
        .externalId("external_id")
        .name("name")
        .meta(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultPaymentMethodId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**email:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**externalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**meta:** `Map<String, String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listCustomersWithSubscriptions() -> ListCustomersWithSubscriptionsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listCustomersWithSubscriptions(
    ListCustomersWithSubscriptionsRequest
        .builder()
        .companyIds(
            Arrays.asList("company_ids")
        )
        .name("name")
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.countCustomers() -> CountCustomersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().countCustomers(
    CountCustomersRequest
        .builder()
        .companyIds(
            Arrays.asList("company_ids")
        )
        .name("name")
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listDiscounts() -> ListDiscountsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listDiscounts(
    ListDiscountsRequest
        .builder()
        .archived(true)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**archived:** `Optional<Boolean>` — Only archived discounts, or only those still offered. Leave empty for both.
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by name.
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.createDiscount(request) -> CreateDiscountResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().createDiscount(
    UpsertDiscountRequestBody
        .builder()
        .appliesTo(DiscountTarget.BASE)
        .duration(DiscountDuration.FOREVER)
        .kind(DiscountKind.FIXED)
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `UpsertDiscountRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getDiscount(discountId) -> GetDiscountResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getDiscount("discount_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**discountId:** `String` — discount_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.updateDiscount(discountId, request) -> UpdateDiscountResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().updateDiscount(
    "discount_id",
    UpsertDiscountRequestBody
        .builder()
        .appliesTo(DiscountTarget.BASE)
        .duration(DiscountDuration.FOREVER)
        .kind(DiscountKind.FIXED)
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**discountId:** `String` — discount_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `UpsertDiscountRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.archiveDiscount(discountId) -> ArchiveDiscountResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().archiveDiscount("discount_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**discountId:** `String` — discount_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getDiscountUsage(discountId) -> GetDiscountUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getDiscountUsage("discount_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**discountId:** `String` — discount_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.countDiscounts() -> CountDiscountsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().countDiscounts(
    CountDiscountsRequest
        .builder()
        .archived(true)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**archived:** `Optional<Boolean>` — Only archived discounts, or only those still offered. Leave empty for both.
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by name.
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listInvoices() -> ListInvoicesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listInvoices(
    ListInvoicesRequest
        .builder()
        .customerExternalId("customer_external_id")
        .subscriptionExternalId("subscription_external_id")
        .companyId("company_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**customerExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**subscriptionExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertInvoice(request) -> UpsertInvoiceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertInvoice(
    CreateInvoiceRequestBody
        .builder()
        .amountDue(1000000L)
        .amountPaid(1000000L)
        .amountRemaining(1000000L)
        .collectionMethod("collection_method")
        .currency(Currency.AED)
        .customerExternalId("customer_external_id")
        .subtotal(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**amountDue:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**amountPaid:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**amountRemaining:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**collectionMethod:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Currency` 
    
</dd>
</dl>

<dl>
<dd>

**customerExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**dueDate:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**endingBalance:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**externalId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**paymentMethodExternalId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**startingBalance:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<InvoiceStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**subscriptionExternalId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**subtotal:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**total:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**url:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.deleteBillingInvoice(billingId) -> DeleteBillingInvoiceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().deleteBillingInvoice("billing_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingId:** `String` — billing_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listMeters() -> ListMetersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listMeters(
    ListMetersRequest
        .builder()
        .displayName("display_name")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**displayName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertBillingMeter(request) -> UpsertBillingMeterResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertBillingMeter(
    CreateMeterRequestBody
        .builder()
        .displayName("display_name")
        .eventName("event_name")
        .eventPayloadKey("event_payload_key")
        .externalId("external_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**displayName:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**eventName:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**eventPayloadKey:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**externalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listPaymentMethods() -> ListPaymentMethodsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listPaymentMethods(
    ListPaymentMethodsRequest
        .builder()
        .customerExternalId("customer_external_id")
        .companyId("company_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**customerExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertPaymentMethod(request) -> UpsertPaymentMethodResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertPaymentMethod(
    CreatePaymentMethodRequestBody
        .builder()
        .customerExternalId("customer_external_id")
        .externalId("external_id")
        .paymentMethodType("payment_method_type")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**accountLast4:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**accountName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**bankName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**billingEmail:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**billingName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**cardBrand:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**cardExpMonth:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**cardExpYear:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**cardLast4:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**customerBillingDetails:** `Optional<PaymentMethodBillingDetailsRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**customerExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**externalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**paymentMethodType:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.deletePaymentMethodByExternalId(billingId) -> DeletePaymentMethodByExternalIdResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().deletePaymentMethodByExternalId("billing_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingId:** `String` — billing_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listBillingPrices() -> ListBillingPricesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listBillingPrices(
    ListBillingPricesRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .productIds(
            Arrays.asList("product_ids")
        )
        .currency(Currency.AED)
        .forInitialPlan(true)
        .forTrialExpiryPlan(true)
        .interval("interval")
        .intervalCount(1000000L)
        .isActive(true)
        .planVersionId("plan_version_id")
        .price(1000000L)
        .productId("product_id")
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .tiersMode(BillingTiersMode.GRADUATED)
        .usageType(BillingPriceUsageType.LICENSED)
        .withMeter(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**currency:** `Optional<Currency>` — Filter for prices in a specific currency (e.g. usd, eur)
    
</dd>
</dl>

<dl>
<dd>

**forInitialPlan:** `Optional<Boolean>` — Filter for prices valid for initial plans (free prices only)
    
</dd>
</dl>

<dl>
<dd>

**forTrialExpiryPlan:** `Optional<Boolean>` — Filter for prices valid for trial expiry plans (free prices only)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**interval:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**intervalCount:** `Optional<Long>` — Filter for prices billed every N intervals; combine with interval (e.g. interval=month, interval_count=3 for quarterly)
    
</dd>
</dl>

<dl>
<dd>

**isActive:** `Optional<Boolean>` — Filter for active prices on active products (defaults to true if not specified)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter for prices belonging to a specific plan version (e.g. the latest published version)
    
</dd>
</dl>

<dl>
<dd>

**price:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**productId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**productIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**tiersMode:** `Optional<BillingTiersMode>` 
    
</dd>
</dl>

<dl>
<dd>

**usageType:** `Optional<BillingPriceUsageType>` 
    
</dd>
</dl>

<dl>
<dd>

**withMeter:** `Optional<Boolean>` — Filter for prices with a meter
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertBillingPrice(request) -> UpsertBillingPriceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertBillingPrice(
    CreateBillingPriceRequestBody
        .builder()
        .billingScheme(BillingPriceScheme.PER_UNIT)
        .currency(Currency.AED)
        .externalAccountId("external_account_id")
        .interval("interval")
        .isActive(true)
        .price(1000000L)
        .priceExternalId("price_external_id")
        .productExternalId("product_external_id")
        .usageType(BillingPriceUsageType.LICENSED)
        .priceTiers(
            Arrays.asList(
                CreateBillingPriceTierRequestBody
                    .builder()
                    .priceExternalId("price_external_id")
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingScheme:** `BillingPriceScheme` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Currency` 
    
</dd>
</dl>

<dl>
<dd>

**externalAccountId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**interval:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**intervalCount:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**isActive:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**meterId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**nickname:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**packageSize:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**price:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**priceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**priceExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**priceTiers:** `List<CreateBillingPriceTierRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**productExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**tiersMode:** `Optional<BillingTiersMode>` 
    
</dd>
</dl>

<dl>
<dd>

**usageType:** `BillingPriceUsageType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.deleteBillingProduct(billingId) -> DeleteBillingProductResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().deleteBillingProduct("billing_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingId:** `String` — billing_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listBillingProductPrices() -> ListBillingProductPricesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listBillingProductPrices(
    ListBillingProductPricesRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .productIds(
            Arrays.asList("product_ids")
        )
        .currency(Currency.AED)
        .forInitialPlan(true)
        .forTrialExpiryPlan(true)
        .interval("interval")
        .intervalCount(1000000L)
        .isActive(true)
        .planVersionId("plan_version_id")
        .price(1000000L)
        .productId("product_id")
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .tiersMode(BillingTiersMode.GRADUATED)
        .usageType(BillingPriceUsageType.LICENSED)
        .withMeter(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**currency:** `Optional<Currency>` — Filter for prices in a specific currency (e.g. usd, eur)
    
</dd>
</dl>

<dl>
<dd>

**forInitialPlan:** `Optional<Boolean>` — Filter for prices valid for initial plans (free prices only)
    
</dd>
</dl>

<dl>
<dd>

**forTrialExpiryPlan:** `Optional<Boolean>` — Filter for prices valid for trial expiry plans (free prices only)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**interval:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**intervalCount:** `Optional<Long>` — Filter for prices billed every N intervals; combine with interval (e.g. interval=month, interval_count=3 for quarterly)
    
</dd>
</dl>

<dl>
<dd>

**isActive:** `Optional<Boolean>` — Filter for active prices on active products (defaults to true if not specified)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter for prices belonging to a specific plan version (e.g. the latest published version)
    
</dd>
</dl>

<dl>
<dd>

**price:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**productId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**productIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**tiersMode:** `Optional<BillingTiersMode>` 
    
</dd>
</dl>

<dl>
<dd>

**usageType:** `Optional<BillingPriceUsageType>` 
    
</dd>
</dl>

<dl>
<dd>

**withMeter:** `Optional<Boolean>` — Filter for prices with a meter
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.deleteProductPrice(billingId) -> DeleteProductPriceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().deleteProductPrice("billing_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingId:** `String` — billing_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertBillingProduct(request) -> UpsertBillingProductResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertBillingProduct(
    CreateBillingProductRequestBody
        .builder()
        .externalId("external_id")
        .price(1.1)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**externalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**isActive:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**price:** `Double` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listBillingProducts() -> ListBillingProductsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listBillingProducts(
    ListBillingProductsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .isActive(true)
        .name("name")
        .priceUsageType(BillingPriceUsageType.LICENSED)
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .recurringChargesOnly(true)
        .withOneTimeCharges(true)
        .withPricesOnly(true)
        .withZeroPrice(true)
        .withoutLinkedToPlan(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**isActive:** `Optional<Boolean>` — Filter products that are active. Defaults to true if not specified
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**priceUsageType:** `Optional<BillingPriceUsageType>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**recurringChargesOnly:** `Optional<Boolean>` — Filter to products that have at least one recurring price
    
</dd>
</dl>

<dl>
<dd>

**withOneTimeCharges:** `Optional<Boolean>` — Filter products that are one time charges
    
</dd>
</dl>

<dl>
<dd>

**withPricesOnly:** `Optional<Boolean>` — Filter products that have prices
    
</dd>
</dl>

<dl>
<dd>

**withZeroPrice:** `Optional<Boolean>` — Filter products that have zero price for free subscription type
    
</dd>
</dl>

<dl>
<dd>

**withoutLinkedToPlan:** `Optional<Boolean>` — Filter products that are not linked to any plan
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.countBillingProducts() -> CountBillingProductsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().countBillingProducts(
    CountBillingProductsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .isActive(true)
        .name("name")
        .priceUsageType(BillingPriceUsageType.LICENSED)
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .recurringChargesOnly(true)
        .withOneTimeCharges(true)
        .withPricesOnly(true)
        .withZeroPrice(true)
        .withoutLinkedToPlan(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**isActive:** `Optional<Boolean>` — Filter products that are active. Defaults to true if not specified
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**priceUsageType:** `Optional<BillingPriceUsageType>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**recurringChargesOnly:** `Optional<Boolean>` — Filter to products that have at least one recurring price
    
</dd>
</dl>

<dl>
<dd>

**withOneTimeCharges:** `Optional<Boolean>` — Filter products that are one time charges
    
</dd>
</dl>

<dl>
<dd>

**withPricesOnly:** `Optional<Boolean>` — Filter products that have prices
    
</dd>
</dl>

<dl>
<dd>

**withZeroPrice:** `Optional<Boolean>` — Filter products that have zero price for free subscription type
    
</dd>
</dl>

<dl>
<dd>

**withoutLinkedToPlan:** `Optional<Boolean>` — Filter products that are not linked to any plan
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listCompanyBillingProfiles() -> ListCompanyBillingProfilesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listCompanyBillingProfiles(
    ListCompanyBillingProfilesRequest
        .builder()
        .companyId("company_id")
        .isDefault(true)
        .providerType(BillingProviderType.METRONOME)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**isDefault:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.updateCompanyBillingProfile(billingProfileId, request) -> UpdateCompanyBillingProfileResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().updateCompanyBillingProfile(
    "billing_profile_id",
    UpdateCompanyBillingProfileRequestBody
        .builder()
        .collectionMethod(BillingCollectionMethod.CHARGE_AUTOMATICALLY)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProfileId:** `String` — billing_profile_id
    
</dd>
</dl>

<dl>
<dd>

**billingDetails:** `Optional<ContractBillingDetailsRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**collectionMethod:** `BillingCollectionMethod` 
    
</dd>
</dl>

<dl>
<dd>

**collector:** `Optional<Collector>` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` 
    
</dd>
</dl>

<dl>
<dd>

**daysUntilDue:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**gatingDays:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**isDefault:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**overdraftLimit:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**paymentGating:** `Optional<PaymentGating>` 
    
</dd>
</dl>

<dl>
<dd>

**paymentMethodId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**prorationBehavior:** `Optional<ProrationBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**purchaseOrder:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getCompanyContract(billingProfileId) -> GetCompanyContractResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getCompanyContract("billing_profile_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProfileId:** `String` — billing_profile_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.downloadContractDocument(billingProfileId) -> InputStream</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().downloadContractDocument("billing_profile_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProfileId:** `String` — billing_profile_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.uploadContractDocument(billingProfileId, request) -> UploadContractDocumentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().uploadContractDocument(
    "billing_profile_id",
    new File("path/to/file"),
    UploadContractDocumentRequest
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProfileId:** `String` — billing_profile_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.deleteContractDocument(billingProfileId) -> DeleteContractDocumentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().deleteContractDocument("billing_profile_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProfileId:** `String` — billing_profile_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getBillingSettings() -> GetBillingSettingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getBillingSettings();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.updateBillingSettings(request) -> UpdateBillingSettingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().updateBillingSettings(
    UpdateBillingSettingsRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**businessDetails:** `Optional<BusinessDetailsRequestBody>` — Who the invoices Schematic issues come from, printed on each one. They replace the details held, and a field left blank clears it. Left out, they stay as they are. An issued invoice keeps the details it was issued with.
    
</dd>
</dl>

<dl>
<dd>

**defaultCollector:** `Optional<Collector>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultProviderType:** `Optional<BillingProviderType>` — The provider that bills new plans and contracts when nothing else names one. Stripe needs a Stripe connection that bills, and Schematic needs Schematic Billing on. Send null to use the connected provider.
    
</dd>
</dl>

<dl>
<dd>

**invoiceEmailMode:** `Optional<InvoiceEmailMode>` — Who Schematic emails each invoice it finalizes to. customer sends it to the billing email on the invoice and needs invoice_reply_to_email. none sends no invoice email. Left out, it stays as it is.
    
</dd>
</dl>

<dl>
<dd>

**invoiceReplyToEmail:** `Optional<String>` — Where a payer's reply to an invoice email goes. Send null to clear it, which needs invoice_email_mode to be none.
    
</dd>
</dl>

<dl>
<dd>

**paymentInstructions:** `Optional<String>` — Free text printed under the total of each invoice Schematic issues, such as bank details. Send null to clear it.
    
</dd>
</dl>

<dl>
<dd>

**schematicBillingEnabled:** `Optional<Boolean>` — Whether Schematic can bill new plans in this environment. Turning it off stops new Schematic-billed plans. Companies Schematic already bills stay on Schematic.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.upsertBillingSubscription(request) -> UpsertBillingSubscriptionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().upsertBillingSubscription(
    CreateBillingSubscriptionRequestBody
        .builder()
        .cancelAtPeriodEnd(true)
        .currency(Currency.AED)
        .customerExternalId("customer_external_id")
        .expiredAt(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .subscriptionExternalId("subscription_external_id")
        .totalPrice(1000000L)
        .discounts(
            Arrays.asList(
                BillingSubscriptionDiscount
                    .builder()
                    .couponExternalId("coupon_external_id")
                    .externalId("external_id")
                    .isActive(true)
                    .startedAt(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
                    .build()
            )
        )
        .productExternalIds(
            Arrays.asList(
                BillingProductPricing
                    .builder()
                    .currency(Currency.AED)
                    .interval("interval")
                    .price(1000000L)
                    .priceExternalId("price_external_id")
                    .productExternalId("product_external_id")
                    .quantity(1000000L)
                    .usageType(BillingPriceUsageType.LICENSED)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**applicationId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**billingCycleAnchor:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**cancelAt:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**cancelAtPeriodEnd:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**cancellationReason:** `Optional<String>` — Why the provider canceled the subscription, such as payment_failed.
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Currency` 
    
</dd>
</dl>

<dl>
<dd>

**customerExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**defaultPaymentMethodExternalId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultPaymentMethodId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**discounts:** `List<BillingSubscriptionDiscount>` 
    
</dd>
</dl>

<dl>
<dd>

**expiredAt:** `OffsetDateTime` 
    
</dd>
</dl>

<dl>
<dd>

**interval:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**metadata:** `Optional<Map<String, Object>>` 
    
</dd>
</dl>

<dl>
<dd>

**pauseBehavior:** `Optional<BillingSubscriptionPauseBehavior>` — How the provider treats invoices while payment collection is paused. Omit it to keep the current pause, send null to clear it, or send a behavior to set one.
    
</dd>
</dl>

<dl>
<dd>

**pauseResumesAt:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**periodEnd:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**periodStart:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**productExternalIds:** `List<BillingProductPricing>` 
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` 
    
</dd>
</dl>

<dl>
<dd>

**startedAt:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**subscriptionExternalId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**totalPrice:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**trialEnd:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**trialEndSetting:** `Optional<BillingSubscriptionTrialEndSetting>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getCompanyNativeSubscription(companyId) -> GetCompanyNativeSubscriptionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getCompanyNativeSubscription("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.applyCompanyDiscount(companyId, request) -> ApplyCompanyDiscountResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().applyCompanyDiscount(
    "company_id",
    ApplyDiscountRequestBody
        .builder()
        .discountId("discount_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**discountId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**start:** `Optional<DiscountStart>` — When the discount begins. Defaults to the subscription's next period.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.endAppliedDiscount(companyId, appliedDiscountId)</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().endAppliedDiscount("company_id", "applied_discount_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**appliedDiscountId:** `String` — applied_discount_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.moveToDefaultPlan(companyId) -> MoveToDefaultPlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().moveToDefaultPlan("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.moveStripeToDefaultPlan(companyId) -> MoveStripeToDefaultPlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().moveStripeToDefaultPlan("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getCompanyTrial(companyId) -> GetCompanyTrialResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getCompanyTrial("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.startCompanyTrial(companyId, request) -> StartCompanyTrialResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().startCompanyTrial(
    "company_id",
    StartCompanyTrialRequestBody
        .builder()
        .cadence(BillingProductPriceInterval.DAY)
        .planId("plan_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**cadence:** `BillingProductPriceInterval` — The unit of how often the plan bills once the trial converts: month or year.
    
</dd>
</dl>

<dl>
<dd>

**cadenceIntervalCount:** `Optional<Long>` — How many cadence units one billing period spans. Defaults to 1; use 3 with month for quarterly.
    
</dd>
</dl>

<dl>
<dd>

**endBehavior:** `Optional<BillingSubscriptionTrialEndSetting>` — What happens when the trial reaches its end date: subscribe starts billing, cancel moves the company off the plan. Defaults to the plan group's trial setting.
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**trialEnd:** `Optional<OffsetDateTime>` — When the trial ends. Defaults to the plan's trial length, then the plan group's, then 14 days. Setting it grants the trial even when the company has used its trial before.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.updateCompanyTrial(companyId, request) -> UpdateCompanyTrialResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().updateCompanyTrial(
    "company_id",
    UpdateCompanyTrialRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**endBehavior:** `Optional<BillingSubscriptionTrialEndSetting>` 
    
</dd>
</dl>

<dl>
<dd>

**trialEnd:** `Optional<OffsetDateTime>` — Moves the end of the trial, and the first billing date with it.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.convertCompanyTrial(companyId) -> ConvertCompanyTrialResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().convertCompanyTrial("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.endCompanyTrial(companyId) -> EndCompanyTrialResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().endCompanyTrial("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getCompanyUpcomingInvoices(companyId) -> GetCompanyUpcomingInvoicesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getCompanyUpcomingInvoices("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.listBillingInvoices() -> ListBillingInvoicesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().listBillingInvoices(
    ListBillingInvoicesRequest
        .builder()
        .companyId("company_id")
        .contractId("contract_id")
        .documentState(InvoiceDocumentState.CREDITED)
        .pastDue(true)
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .status(InvoiceStatus.DRAFT)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**contractId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**documentState:** `Optional<InvoiceDocumentState>` 
    
</dd>
</dl>

<dl>
<dd>

**pastDue:** `Optional<Boolean>` — Only open invoices with an amount left to pay whose due date has passed.
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` — Only invoices from this billing provider. Leave empty for invoices from Schematic and Stripe.
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by invoice number, provider invoice ID or company name.
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<InvoiceStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.getBillingInvoice(invoiceId) -> GetBillingInvoiceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().getBillingInvoice("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.chargeNativeInvoice(invoiceId) -> ChargeNativeInvoiceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().chargeNativeInvoice("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.exportNativeInvoice(invoiceId) -> InputStream</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().exportNativeInvoice("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.finalizeNativeInvoice(invoiceId) -> FinalizeNativeInvoiceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().finalizeNativeInvoice("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.reissueNativeInvoiceLink(invoiceId) -> ReissueNativeInvoiceLinkResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().reissueNativeInvoiceLink("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.revokeNativeInvoiceLink(invoiceId) -> RevokeNativeInvoiceLinkResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().revokeNativeInvoiceLink("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.markBillingInvoicePaid(invoiceId, request) -> MarkBillingInvoicePaidResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().markBillingInvoicePaid(
    "invoice_id",
    MarkInvoicePaidRequestBody
        .builder()
        .idempotencyKey("idempotency_key")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>

<dl>
<dd>

**amount:** `Optional<Long>` — Amount paid, in minor units of the invoice's currency. Leave empty to mark the whole remaining amount as paid.
    
</dd>
</dl>

<dl>
<dd>

**idempotencyKey:** `String` — A retry with the same key records the payment once.
    
</dd>
</dl>

<dl>
<dd>

**reference:** `Optional<String>` — A note that identifies the payment, such as a bank transfer reference.
    
</dd>
</dl>

<dl>
<dd>

**settledAt:** `Optional<OffsetDateTime>` — When the payment arrived. Defaults to now, and cannot be in the future.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.updateInvoicePaymentOptions(invoiceId, request) -> UpdateInvoicePaymentOptionsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().updateInvoicePaymentOptions(
    "invoice_id",
    UpdateInvoicePaymentOptionsRequestBody
        .builder()
        .collector(Collector.EXTERNAL)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>

<dl>
<dd>

**collector:** `Collector` — Who collects the invoice: external, when you collect it yourself, or stripe_payments, which lets the customer pay by card from the invoice page and charges the card on the billing profile when there is one.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.downloadNativeInvoicePdf(invoiceId) -> InputStream</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().downloadNativeInvoicePdf("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.voidNativeInvoice(invoiceId) -> VoidNativeInvoiceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().voidNativeInvoice("invoice_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.voidAndReissueInvoice(invoiceId, request) -> VoidAndReissueInvoiceResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().voidAndReissueInvoice(
    "invoice_id",
    VoidAndReissueInvoiceRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**invoiceId:** `String` — invoice_id
    
</dd>
</dl>

<dl>
<dd>

**sendEmail:** `Optional<Boolean>` — Whether to email the new invoice to the billing email. Defaults to true.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.billing.countBillingInvoices() -> CountBillingInvoicesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.billing().countBillingInvoices(
    CountBillingInvoicesRequest
        .builder()
        .companyId("company_id")
        .contractId("contract_id")
        .documentState(InvoiceDocumentState.CREDITED)
        .pastDue(true)
        .providerType(BillingProviderType.METRONOME)
        .q("q")
        .status(InvoiceStatus.DRAFT)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**contractId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**documentState:** `Optional<InvoiceDocumentState>` 
    
</dd>
</dl>

<dl>
<dd>

**pastDue:** `Optional<Boolean>` — Only open invoices with an amount left to pay whose due date has passed.
    
</dd>
</dl>

<dl>
<dd>

**providerType:** `Optional<BillingProviderType>` — Only invoices from this billing provider. Leave empty for invoices from Schematic and Stripe.
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by invoice number, provider invoice ID or company name.
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<InvoiceStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## credits
<details><summary><code>client.credits.listBillingCredits() -> ListBillingCreditsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listBillingCredits(
    ListBillingCreditsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .name("name")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.createBillingCredit(request) -> CreateBillingCreditResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().createBillingCredit(
    CreateBillingCreditRequestBody
        .builder()
        .currency(Currency.AED)
        .description("description")
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**burnStrategy:** `Optional<BillingCreditBurnStrategy>` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Currency` 
    
</dd>
</dl>

<dl>
<dd>

**currencyPrices:** `Optional<List<CreditCurrencyPriceRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultExpiryUnit:** `Optional<BillingCreditExpiryUnit>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultExpiryUnitCount:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultRolloverPolicy:** `Optional<BillingCreditRolloverPolicy>` 
    
</dd>
</dl>

<dl>
<dd>

**description:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**icon:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**perUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**perUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**pluralName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**singularName:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.getSingleBillingCredit(creditId) -> GetSingleBillingCreditResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().getSingleBillingCredit("credit_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditId:** `String` — credit_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.updateBillingCredit(creditId, request) -> UpdateBillingCreditResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().updateBillingCredit(
    "credit_id",
    UpdateBillingCreditRequestBody
        .builder()
        .description("description")
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditId:** `String` — credit_id
    
</dd>
</dl>

<dl>
<dd>

**burnStrategy:** `Optional<BillingCreditBurnStrategy>` 
    
</dd>
</dl>

<dl>
<dd>

**currencyPrices:** `Optional<List<CreditCurrencyPriceRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultExpiryUnit:** `Optional<BillingCreditExpiryUnit>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultExpiryUnitCount:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**defaultRolloverPolicy:** `Optional<BillingCreditRolloverPolicy>` 
    
</dd>
</dl>

<dl>
<dd>

**description:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**icon:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**perUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**perUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**pluralName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**singularName:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.softDeleteBillingCredit(creditId) -> SoftDeleteBillingCreditResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().softDeleteBillingCredit("credit_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditId:** `String` — credit_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listCompanyCreditBalances() -> ListCompanyCreditBalancesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listCompanyCreditBalances(
    ListCompanyCreditBalancesRequest
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.getCreditBalanceTimeSeries() -> GetCreditBalanceTimeSeriesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().getCreditBalanceTimeSeries(
    GetCreditBalanceTimeSeriesRequest
        .builder()
        .billingCreditId("billing_credit_id")
        .companyId("company_id")
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingCreditId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `OffsetDateTime` 
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `OffsetDateTime` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listCreditBundles() -> ListCreditBundlesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listCreditBundles(
    ListCreditBundlesRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .creditId("credit_id")
        .status(BillingCreditBundleStatus.ACTIVE)
        .bundleType("fixed")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**creditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<BillingCreditBundleStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**bundleType:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.createCreditBundle(request) -> CreateCreditBundleResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().createCreditBundle(
    CreateCreditBundleRequestBody
        .builder()
        .bundleName("bundle_name")
        .creditId("credit_id")
        .currency(Currency.AED)
        .pricePerUnit(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**bundleName:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**bundleType:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**compatiblePlanIds:** `Optional<List<String>>` — Plans whose companies may purchase this bundle. Omitted or empty means the bundle is purchasable on every plan.
    
</dd>
</dl>

<dl>
<dd>

**creditId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Currency` 
    
</dd>
</dl>

<dl>
<dd>

**currencyPrices:** `Optional<List<CreditBundleCurrencyPriceRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryType:** `Optional<BillingCreditExpiryType>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryUnit:** `Optional<BillingCreditExpiryUnit>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryUnitCount:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**pricePerUnit:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**pricePerUnitDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quantity:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<BillingCreditBundleStatus>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.getCreditBundle(bundleId) -> GetCreditBundleResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().getCreditBundle("bundle_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**bundleId:** `String` — bundle_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.updateCreditBundleDetails(bundleId, request) -> UpdateCreditBundleDetailsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().updateCreditBundleDetails(
    "bundle_id",
    UpdateCreditBundleDetailsRequestBody
        .builder()
        .bundleName("bundle_name")
        .pricePerUnit(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**bundleId:** `String` — bundle_id
    
</dd>
</dl>

<dl>
<dd>

**bundleName:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**compatiblePlanIds:** `Optional<List<String>>` — Plans whose companies may purchase this bundle. Omitted leaves compatibility unchanged; empty resets the bundle to purchasable on every plan.
    
</dd>
</dl>

<dl>
<dd>

**currencyPrices:** `Optional<List<CreditBundleCurrencyPriceRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryType:** `Optional<BillingCreditExpiryType>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryUnit:** `Optional<BillingCreditExpiryUnit>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryUnitCount:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**pricePerUnit:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**pricePerUnitDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quantity:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<BillingCreditBundleStatus>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.deleteCreditBundle(bundleId) -> DeleteCreditBundleResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().deleteCreditBundle("bundle_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**bundleId:** `String` — bundle_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.countCreditBundles() -> CountCreditBundlesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().countCreditBundles(
    CountCreditBundlesRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .creditId("credit_id")
        .status(BillingCreditBundleStatus.ACTIVE)
        .bundleType("fixed")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**creditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<BillingCreditBundleStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**bundleType:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listCompanyCreditOverdrafts() -> ListCompanyCreditOverdraftsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listCompanyCreditOverdrafts(
    ListCompanyCreditOverdraftsRequest
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — The company whose overdraft limits to list.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.saveCompanyCreditOverdraft(request) -> SaveCompanyCreditOverdraftResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().saveCompanyCreditOverdraft(
    SaveCompanyCreditOverdraftRequestBody
        .builder()
        .companyId("company_id")
        .creditId("credit_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — The company the limit applies to.
    
</dd>
</dl>

<dl>
<dd>

**creditId:** `String` — The credit the limit applies to.
    
</dd>
</dl>

<dl>
<dd>

**overdraftLimit:** `Optional<Double>` — The most the company's balance may go below zero, in credits. Caps the plan's default and any limit the company sets itself; it never raises them. Omit to leave the admin limit as it is.
    
</dd>
</dl>

<dl>
<dd>

**postpaidEnabled:** `Optional<Boolean>` — Whether the company is billed in arrears for this credit. False stops usage at a zero balance; charges already accrued still invoice. Turning it off needs the plan's credit grant to allow it; turning it back on is always allowed. Omit to leave it as it is.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.deleteCompanyCreditOverdraft(companyId, creditId)</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().deleteCompanyCreditOverdraft("company_id", "credit_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**creditId:** `String` — credit_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.countBillingCredits() -> CountBillingCreditsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().countBillingCredits(
    CountBillingCreditsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .name("name")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.deductCompanyCredits(request) -> DeductCompanyCreditsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().deductCompanyCredits(
    DeductCompanyCreditsRequestBody
        .builder()
        .companyId("company_id")
        .creditId("credit_id")
        .quantity(1.1)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**creditId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**idempotencyKey:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quantity:** `Double` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.zeroOutGrant(grantId, request) -> ZeroOutGrantResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().zeroOutGrant(
    "grant_id",
    ZeroOutGrantRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**grantId:** `String` — grant_id
    
</dd>
</dl>

<dl>
<dd>

**reason:** `Optional<BillingCreditGrantZeroedOutReason>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.grantBillingCreditsToCompany(request) -> GrantBillingCreditsToCompanyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().grantBillingCreditsToCompany(
    CreateCompanyCreditGrant
        .builder()
        .companyId("company_id")
        .creditId("credit_id")
        .quantity(1000000L)
        .reason(BillingCreditGrantReason.ADJUSTMENT)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingPeriodsCount:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**creditBundleId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**creditId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` 
    
</dd>
</dl>

<dl>
<dd>

**expiresAt:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryType:** `Optional<BillingCreditExpiryType>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryUnit:** `Optional<BillingCreditExpiryUnit>` 
    
</dd>
</dl>

<dl>
<dd>

**expiryUnitCount:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**quantity:** `Long` 
    
</dd>
</dl>

<dl>
<dd>

**reason:** `BillingCreditGrantReason` 
    
</dd>
</dl>

<dl>
<dd>

**renewalEnabled:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**renewalPeriod:** `Optional<BillingPlanCreditGrantResetStart>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.countCompanyGrants() -> CountCompanyGrantsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().countCompanyGrants(
    CountCompanyGrantsRequest
        .builder()
        .companyId("company_id")
        .order(CreditGrantSortOrder.CREATED_AT)
        .dir(SortDirection.ASC)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**order:** `Optional<CreditGrantSortOrder>` 
    
</dd>
</dl>

<dl>
<dd>

**dir:** `Optional<SortDirection>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listCompanyGrants() -> ListCompanyGrantsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listCompanyGrants(
    ListCompanyGrantsRequest
        .builder()
        .companyId("company_id")
        .order(CreditGrantSortOrder.CREATED_AT)
        .dir(SortDirection.ASC)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**order:** `Optional<CreditGrantSortOrder>` 
    
</dd>
</dl>

<dl>
<dd>

**dir:** `Optional<SortDirection>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.countBillingCreditsGrants() -> CountBillingCreditsGrantsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().countBillingCreditsGrants(
    CountBillingCreditsGrantsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .creditId("credit_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listGrantsForCredit() -> ListGrantsForCreditResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listGrantsForCredit(
    ListGrantsForCreditRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .creditId("credit_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.acquireCreditLease(request) -> AcquireCreditLeaseResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().acquireCreditLease(
    AcquireCreditLeaseRequestBody
        .builder()
        .companyId("company_id")
        .creditTypeId("credit_type_id")
        .requestedAmount(1.1)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**creditTypeId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**expiresAt:** `Optional<OffsetDateTime>` — When the hold lapses if the lease is never released; defaults to five minutes from now and may be at most one hour out. The unspent hold is refunded on expiry
    
</dd>
</dl>

<dl>
<dd>

**requestedAmount:** `Double` 
    
</dd>
</dl>

<dl>
<dd>

**userId:** `Optional<String>` — The user drawing the hold, so a user-scope spend policy applies to it
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.extendCreditLease(leaseId, request) -> ExtendCreditLeaseResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().extendCreditLease(
    "lease_id",
    ExtendCreditLeaseRequestBody
        .builder()
        .additionalAmount(1.1)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**leaseId:** `String` — lease_id
    
</dd>
</dl>

<dl>
<dd>

**additionalAmount:** `Double` 
    
</dd>
</dl>

<dl>
<dd>

**expiresAt:** `Optional<OffsetDateTime>` — Pushes the lease's expiry out; may be at most one hour from now. Leave unset to keep the expiry the lease already has
    
</dd>
</dl>

<dl>
<dd>

**idempotencyKey:** `Optional<String>` — A caller-chosen key for safe retries: a second request with the same key returns the lease as it stands instead of growing it again. Keys are unique per environment across every extend
    
</dd>
</dl>

<dl>
<dd>

**userId:** `Optional<String>` — The user drawing the top-up, so a user-scope spend policy applies to it
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.releaseCreditLease(leaseId) -> ReleaseCreditLeaseResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().releaseCreditLease("lease_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**leaseId:** `String` — lease_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listBillingPlanCreditGrants() -> ListBillingPlanCreditGrantsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listBillingPlanCreditGrants(
    ListBillingPlanCreditGrantsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .planIds(
            Arrays.asList("plan_ids")
        )
        .planVersionIds(
            Arrays.asList("plan_version_ids")
        )
        .creditId("credit_id")
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.createBillingPlanCreditGrant(request) -> CreateBillingPlanCreditGrantResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().createBillingPlanCreditGrant(
    CreateBillingPlanCreditGrantRequestBody
        .builder()
        .creditAmount(1000000L)
        .creditId("credit_id")
        .planId("plan_id")
        .resetCadence(BillingPlanCreditGrantResetCadence.DAILY)
        .resetStart(BillingPlanCreditGrantResetStart.BILLING_PERIOD)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `CreateBillingPlanCreditGrantRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.getSingleBillingPlanCreditGrant(planGrantId) -> GetSingleBillingPlanCreditGrantResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().getSingleBillingPlanCreditGrant("plan_grant_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planGrantId:** `String` — plan_grant_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.updateBillingPlanCreditGrant(planGrantId, request) -> UpdateBillingPlanCreditGrantResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().updateBillingPlanCreditGrant(
    "plan_grant_id",
    UpdateBillingPlanCreditGrantRequestBody
        .builder()
        .resetCadence(BillingPlanCreditGrantResetCadence.DAILY)
        .resetStart(BillingPlanCreditGrantResetStart.BILLING_PERIOD)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planGrantId:** `String` — plan_grant_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `UpdateBillingPlanCreditGrantRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.deleteBillingPlanCreditGrant(planGrantId) -> DeleteBillingPlanCreditGrantResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().deleteBillingPlanCreditGrant(
    "plan_grant_id",
    DeleteBillingPlanCreditGrantRequest
        .builder()
        .applyToExisting(true)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planGrantId:** `String` — plan_grant_id
    
</dd>
</dl>

<dl>
<dd>

**applyToExisting:** `Optional<Boolean>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.countBillingPlanCreditGrants() -> CountBillingPlanCreditGrantsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().countBillingPlanCreditGrants(
    CountBillingPlanCreditGrantsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .planIds(
            Arrays.asList("plan_ids")
        )
        .planVersionIds(
            Arrays.asList("plan_version_ids")
        )
        .creditId("credit_id")
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.reserveCredits(request) -> ReserveCreditsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().reserveCredits(
    ReserveCreditsRequestBody
        .builder()
        .amount(1.1)
        .companyId("company_id")
        .creditTypeId("credit_type_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**amount:** `Double` — Credits to hold for the operation. The full amount must be available; a partial hold is never taken
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**creditTypeId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**expiresAt:** `Optional<OffsetDateTime>` — When the hold lapses if no track event settles it; defaults to one minute from now and may be at most 24 hours out. The unspent hold is refunded on expiry
    
</dd>
</dl>

<dl>
<dd>

**idempotencyKey:** `Optional<String>` — A caller-chosen key for safe retries: a second request with the same key returns the original reservation instead of taking another hold
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.releaseCreditReservation(reservationId) -> ReleaseCreditReservationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().releaseCreditReservation("reservation_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**reservationId:** `String` — reservation_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listCreditSpendPolicies() -> ListCreditSpendPoliciesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listCreditSpendPolicies(
    ListCreditSpendPoliciesRequest
        .builder()
        .userIds(
            Arrays.asList("user_ids")
        )
        .billingCreditId("billing_credit_id")
        .companyId("company_id")
        .scopeType(CreditSpendPolicyScope.COMPANY)
        .userId("user_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**scopeType:** `Optional<CreditSpendPolicyScope>` 
    
</dd>
</dl>

<dl>
<dd>

**userId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**userIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.createCreditSpendPolicy(request) -> CreateCreditSpendPolicyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().createCreditSpendPolicy(
    CreateCreditSpendPolicyRequestBody
        .builder()
        .billingCreditId("billing_credit_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingCreditId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `Optional<String>` — The company the cap applies in. Alone, it caps the whole company. With user_id, it caps that user's spend in this company. Required with user_id when the user belongs to more than one company.
    
</dd>
</dl>

<dl>
<dd>

**label:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**maxPerDraw:** `Optional<Double>` — The largest number of credits a single draw may spend. Set either this or window_amount.
    
</dd>
</dl>

<dl>
<dd>

**userId:** `Optional<String>` — The user the cap applies to. The user must belong to company_id, and with no company_id, to exactly one company.
    
</dd>
</dl>

<dl>
<dd>

**windowAmount:** `Optional<Double>` — The number of credits the company or user may spend in one window. Set either this or max_per_draw.
    
</dd>
</dl>

<dl>
<dd>

**windowUnit:** `Optional<CreditSpendWindowUnit>` — The window that window_amount applies to: one UTC hour, one UTC day, one week from Monday 00:00 UTC, one calendar month from the 1st 00:00 UTC, or the company's current billing period. billing_period applies to company policies only, and a company without an active subscription falls back to the calendar month. Required with window_amount.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.getCreditSpendPolicy(spendPolicyId) -> GetCreditSpendPolicyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().getCreditSpendPolicy("spend_policy_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**spendPolicyId:** `String` — spend_policy_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.updateCreditSpendPolicy(spendPolicyId, request) -> UpdateCreditSpendPolicyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().updateCreditSpendPolicy(
    "spend_policy_id",
    UpdateCreditSpendPolicyRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**spendPolicyId:** `String` — spend_policy_id
    
</dd>
</dl>

<dl>
<dd>

**label:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**maxPerDraw:** `Optional<Double>` 
    
</dd>
</dl>

<dl>
<dd>

**windowAmount:** `Optional<Double>` 
    
</dd>
</dl>

<dl>
<dd>

**windowUnit:** `Optional<CreditSpendWindowUnit>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.deleteCreditSpendPolicy(spendPolicyId) -> DeleteCreditSpendPolicyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().deleteCreditSpendPolicy("spend_policy_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**spendPolicyId:** `String` — spend_policy_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.countCreditSpendPolicies() -> CountCreditSpendPoliciesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().countCreditSpendPolicies(
    CountCreditSpendPoliciesRequest
        .builder()
        .userIds(
            Arrays.asList("user_ids")
        )
        .billingCreditId("billing_credit_id")
        .companyId("company_id")
        .scopeType(CreditSpendPolicyScope.COMPANY)
        .userId("user_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**scopeType:** `Optional<CreditSpendPolicyScope>` 
    
</dd>
</dl>

<dl>
<dd>

**userId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**userIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.getCreditSpendPolicyUsage() -> GetCreditSpendPolicyUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().getCreditSpendPolicyUsage(
    GetCreditSpendPolicyUsageRequest
        .builder()
        .companyId("company_id")
        .userIds(
            Arrays.asList("user_ids")
        )
        .billingCreditId("billing_credit_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**userIds:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.listCreditEventLedger() -> ListCreditEventLedgerResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().listCreditEventLedger(
    ListCreditEventLedgerRequest
        .builder()
        .companyId("company_id")
        .billingCreditId("billing_credit_id")
        .endTime("end_time")
        .eventType(CreditEventType.ADJUSTMENT)
        .featureId("feature_id")
        .sourceEventId("source_event_id")
        .startTime("start_time")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**eventType:** `Optional<CreditEventType>` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**sourceEventId:** `Optional<String>` — Return only entries drawn by this track or inference event. Pass the event ID that POST /events returned for it.
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.getCreditEventLedgerEntry(ledgerEntryId) -> GetCreditEventLedgerEntryResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().getCreditEventLedgerEntry("ledger_entry_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ledgerEntryId:** `String` — ledger_entry_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.credits.countCreditEventLedger() -> CountCreditEventLedgerResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.credits().countCreditEventLedger(
    CountCreditEventLedgerRequest
        .builder()
        .companyId("company_id")
        .billingCreditId("billing_credit_id")
        .endTime("end_time")
        .eventType(CreditEventType.ADJUSTMENT)
        .featureId("feature_id")
        .sourceEventId("source_event_id")
        .startTime("start_time")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**eventType:** `Optional<CreditEventType>` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**sourceEventId:** `Optional<String>` — Return only entries drawn by this track or inference event. Pass the event ID that POST /events returned for it.
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## catalogs
<details><summary><code>client.catalogs.listCatalogs() -> ListCatalogsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().listCatalogs(
    ListCatalogsRequest
        .builder()
        .isDefault(true)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**isDefault:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by catalog name
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.createCatalog(request) -> CreateCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().createCatalog(
    CreateCatalogRequestBody
        .builder()
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**description:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.getCatalog(catalogId) -> GetCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().getCatalog("catalog_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.updateCatalog(catalogId, request) -> UpdateCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().updateCatalog(
    "catalog_id",
    UpdateCatalogRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>

<dl>
<dd>

**description:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**isDefault:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.deleteCatalog(catalogId) -> DeleteCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().deleteCatalog("catalog_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.getConfiguration(catalogId) -> GetConfigurationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().getConfiguration("catalog_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.updateConfiguration(catalogId, request) -> UpdateConfigurationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().updateConfiguration(
    "catalog_id",
    UpdateCatalogConfigurationRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>

<dl>
<dd>

**billingProvider:** `Optional<BillingProviderType>` — Who bills this catalog's plans in the request environment: stripe or schematic. The catalog then offers only the plans, add-ons and credit bundles that provider bills, and plans that bill nothing. Send null to offer them all.
    
</dd>
</dl>

<dl>
<dd>

**customCreditAmounts:** `Optional<List<CatalogCustomCreditAmount>>` — Credit types buyers may purchase in any amount, one entry per credit type, replacing the request environment's rules. An empty list turns the rule off.
    
</dd>
</dl>

<dl>
<dd>

**customPlanCtaText:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlanCtaUrl:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlanPriceText:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlansVisible:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedAddOns:** `Optional<List<CatalogConfigOrderedPlan>>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedBundles:** `Optional<List<CatalogConfigOrderedBundle>>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedPlans:** `Optional<List<CatalogConfigOrderedPlan>>` 
    
</dd>
</dl>

<dl>
<dd>

**pricingModel:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**pricingUrl:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.getCreditBundlesInCatalog(catalogId) -> GetCreditBundlesInCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().getCreditBundlesInCatalog("catalog_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.addCreditBundle(catalogId, creditBundleId)</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().addCreditBundle("catalog_id", "credit_bundle_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>

<dl>
<dd>

**creditBundleId:** `String` — credit_bundle_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.removeCreditBundle(catalogId, creditBundleId)</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().removeCreditBundle("catalog_id", "credit_bundle_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>

<dl>
<dd>

**creditBundleId:** `String` — credit_bundle_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.getDerivedFeatures(catalogId) -> GetDerivedFeaturesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().getDerivedFeatures("catalog_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.getPlansInCatalog(catalogId) -> GetPlansInCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().getPlansInCatalog("catalog_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.addPlan(catalogId, planId)</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().addPlan("catalog_id", "plan_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.removePlan(catalogId, planId)</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().removePlan("catalog_id", "plan_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.getPublicCatalog() -> GetPublicCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().getPublicCatalog();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.catalogs.getPublicCatalogById(catalogId) -> GetPublicCatalogByIdResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.catalogs().getPublicCatalogById("catalog_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**catalogId:** `String` — catalog_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## checkout
<details><summary><code>client.checkout.internal(request) -> CheckoutInternalResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().internal(
    ChangeSubscriptionInternalRequestBody
        .builder()
        .companyId("company_id")
        .newPlanId("new_plan_id")
        .newPriceId("new_price_id")
        .skipTrial(true)
        .addOnIds(
            Arrays.asList(
                UpdateAddOnRequestBody
                    .builder()
                    .addOnId("add_on_id")
                    .priceId("price_id")
                    .build()
            )
        )
        .autoTopupOverrides(
            Arrays.asList(
                UpdateAutoTopupOverrideRequestBody
                    .builder()
                    .planCreditGrantId("plan_credit_grant_id")
                    .build()
            )
        )
        .creditBundles(
            Arrays.asList(
                UpdateCreditBundleRequestBody
                    .builder()
                    .bundleId("bundle_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .customCreditAmounts(
            Arrays.asList(
                UpdateCustomCreditAmountRequestBody
                    .builder()
                    .catalogId("catalog_id")
                    .creditId("credit_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .customFieldValues(
            Arrays.asList(
                CheckoutFieldValue
                    .builder()
                    .id("id")
                    .value("value")
                    .build()
            )
        )
        .payInAdvance(
            Arrays.asList(
                UpdatePayInAdvanceRequestBody
                    .builder()
                    .priceId("price_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `ChangeSubscriptionInternalRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.getCheckoutData(request) -> GetCheckoutDataResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().getCheckoutData(
    CheckoutDataRequestBody
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` 
    
</dd>
</dl>

<dl>
<dd>

**selectedPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**selectedPlanVersionId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.previewCheckoutInternal(request) -> PreviewCheckoutInternalResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().previewCheckoutInternal(
    ChangeSubscriptionInternalRequestBody
        .builder()
        .companyId("company_id")
        .newPlanId("new_plan_id")
        .newPriceId("new_price_id")
        .skipTrial(true)
        .addOnIds(
            Arrays.asList(
                UpdateAddOnRequestBody
                    .builder()
                    .addOnId("add_on_id")
                    .priceId("price_id")
                    .build()
            )
        )
        .autoTopupOverrides(
            Arrays.asList(
                UpdateAutoTopupOverrideRequestBody
                    .builder()
                    .planCreditGrantId("plan_credit_grant_id")
                    .build()
            )
        )
        .creditBundles(
            Arrays.asList(
                UpdateCreditBundleRequestBody
                    .builder()
                    .bundleId("bundle_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .customCreditAmounts(
            Arrays.asList(
                UpdateCustomCreditAmountRequestBody
                    .builder()
                    .catalogId("catalog_id")
                    .creditId("credit_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .customFieldValues(
            Arrays.asList(
                CheckoutFieldValue
                    .builder()
                    .id("id")
                    .value("value")
                    .build()
            )
        )
        .payInAdvance(
            Arrays.asList(
                UpdatePayInAdvanceRequestBody
                    .builder()
                    .priceId("price_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `ChangeSubscriptionInternalRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.getCompanyBillingDetails(companyId) -> GetCompanyBillingDetailsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().getCompanyBillingDetails("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.updateCompanyBillingDetails(companyId, request) -> UpdateCompanyBillingDetailsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().updateCompanyBillingDetails(
    "company_id",
    UpdateCompanyBillingDetailsRequestBody
        .builder()
        .values(
            Arrays.asList(
                CheckoutFieldValue
                    .builder()
                    .id("id")
                    .value("value")
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**address:** `Optional<CustomerBillingAddress>` 
    
</dd>
</dl>

<dl>
<dd>

**email:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**legalName:** `Optional<String>` — The legal entity a Schematic invoice is addressed to, in place of the company name. A blank one clears it. Stripe does not receive it.
    
</dd>
</dl>

<dl>
<dd>

**phone:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**taxId:** `Optional<TaxIdInput>` 
    
</dd>
</dl>

<dl>
<dd>

**values:** `List<CheckoutFieldValue>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.managePlan(request) -> ManagePlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().managePlan(
    ManagePlanRequest
        .builder()
        .companyId("company_id")
        .addOnSelections(
            Arrays.asList(
                PlanSelection
                    .builder()
                    .planId("plan_id")
                    .build()
            )
        )
        .creditBundles(
            Arrays.asList(
                UpdateCreditBundleRequestBody
                    .builder()
                    .bundleId("bundle_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .customFieldValues(
            Arrays.asList(
                CheckoutFieldValue
                    .builder()
                    .id("id")
                    .value("value")
                    .build()
            )
        )
        .payInAdvanceEntitlements(
            Arrays.asList(
                UpdatePayInAdvanceRequestBody
                    .builder()
                    .priceId("price_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `ManagePlanRequest` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.previewManagePlan(request) -> PreviewManagePlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().previewManagePlan(
    ManagePlanRequest
        .builder()
        .companyId("company_id")
        .addOnSelections(
            Arrays.asList(
                PlanSelection
                    .builder()
                    .planId("plan_id")
                    .build()
            )
        )
        .creditBundles(
            Arrays.asList(
                UpdateCreditBundleRequestBody
                    .builder()
                    .bundleId("bundle_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .customFieldValues(
            Arrays.asList(
                CheckoutFieldValue
                    .builder()
                    .id("id")
                    .value("value")
                    .build()
            )
        )
        .payInAdvanceEntitlements(
            Arrays.asList(
                UpdatePayInAdvanceRequestBody
                    .builder()
                    .priceId("price_id")
                    .quantity(1000000L)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `ManagePlanRequest` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.cancelSubscription(request) -> CancelSubscriptionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().cancelSubscription(
    CancelSubscriptionRequest
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**cancelImmediately:** `Optional<Boolean>` — If false, subscription cancels at period end. Defaults to true.
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**prorate:** `Optional<Boolean>` — If true and cancel_immediately is true, issue prorated credit. Defaults to true.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.pauseSubscription(request) -> PauseSubscriptionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().pauseSubscription(
    PauseSubscriptionRequest
        .builder()
        .companyId("company_id")
        .months(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**months:** `Long` — How many months to pause for, counted from the end of the current billing period. Between 1 and 6.
    
</dd>
</dl>

<dl>
<dd>

**subscriptionExternalId:** `Optional<String>` — The payment provider's ID for the subscription to pause. Required when the company has more than one subscription; otherwise defaults to its only one.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.resumeSubscription(request) -> ResumeSubscriptionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().resumeSubscription(
    ResumeSubscriptionRequest
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**subscriptionExternalId:** `Optional<String>` — The payment provider's ID for the subscription to resume. Required when the company has more than one subscription; otherwise defaults to its only one.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.checkout.updateCustomerSubscriptionTrialEnd(subscriptionId, request) -> UpdateCustomerSubscriptionTrialEndResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.checkout().updateCustomerSubscriptionTrialEnd(
    "subscription_id",
    UpdateTrialEndRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**subscriptionId:** `String` — subscription_id
    
</dd>
</dl>

<dl>
<dd>

**trialEnd:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## companies
<details><summary><code>client.companies.listCompanies() -> ListCompaniesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().listCompanies(
    ListCompaniesRequest
        .builder()
        .creditTypeIds(
            Arrays.asList("credit_type_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .planIds(
            Arrays.asList("plan_ids")
        )
        .planVersionIds(
            Arrays.asList("plan_version_ids")
        )
        .subscriptionStatuses(
            Arrays.asList(SubscriptionStatus.ACTIVE)
        )
        .subscriptionTypes(
            Arrays.asList(SubscriptionType.FREE)
        )
        .cancelAtPeriodEnd(true)
        .companyType("company_type")
        .excludeChildren(true)
        .hasScheduledDowngrade(true)
        .monetizedSubscriptions(true)
        .parentId("parent_id")
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .planVersionUnpublished(true)
        .q("q")
        .sortOrderColumn("sort_order_column")
        .sortOrderDirection(SortDirection.ASC)
        .withEntitlementFor("with_entitlement_for")
        .withoutFeatureOverrideFor("without_feature_override_for")
        .withoutPlan(true)
        .withoutSubscription(true)
        .withSubscription(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**cancelAtPeriodEnd:** `Optional<Boolean>` — If true, filter companies with an active subscription that is set to cancel at the end of the current period; if false, filter companies without one
    
</dd>
</dl>

<dl>
<dd>

**companyType:** `Optional<String>` — Filter companies by their type label
    
</dd>
</dl>

<dl>
<dd>

**creditTypeIds:** `Optional<String>` — Filter companies by one or more credit type IDs (each ID starts with bcrd_)
    
</dd>
</dl>

<dl>
<dd>

**excludeChildren:** `Optional<Boolean>` — If true, leave out companies that have a parent. Ignored when parent_id or ids is set.
    
</dd>
</dl>

<dl>
<dd>

**hasScheduledDowngrade:** `Optional<Boolean>` — If true, filter companies that have a pending scheduled downgrade; if false, filter companies that do not
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter companies by multiple company IDs (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**monetizedSubscriptions:** `Optional<Boolean>` — Filter companies that have monetized subscriptions
    
</dd>
</dl>

<dl>
<dd>

**parentId:** `Optional<String>` — Filter to the children of this company (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` — Filter companies by plan ID (starts with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planIds:** `Optional<String>` — Filter companies by one or more plan IDs (each ID starts with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter companies by plan version ID (starts with plvr_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionIds:** `Optional<String>` — Filter companies by one or more plan version IDs (each ID starts with plvr_). Takes precedence over plan_version_id when set.
    
</dd>
</dl>

<dl>
<dd>

**planVersionUnpublished:** `Optional<Boolean>` — Filter companies assigned to a plan version that is no longer published, meaning the plan has since moved on to a newer version
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for companies by name, keys or string traits
    
</dd>
</dl>

<dl>
<dd>

**sortOrderColumn:** `Optional<String>` — Column to sort by (e.g. name, created_at, last_seen_at)
    
</dd>
</dl>

<dl>
<dd>

**sortOrderDirection:** `Optional<SortDirection>` — Direction to sort by (asc or desc)
    
</dd>
</dl>

<dl>
<dd>

**subscriptionStatuses:** `Optional<SubscriptionStatus>` — Filter companies by one or more subscription statuses
    
</dd>
</dl>

<dl>
<dd>

**subscriptionTypes:** `Optional<SubscriptionType>` — Filter companies by one or more subscription types
    
</dd>
</dl>

<dl>
<dd>

**withEntitlementFor:** `Optional<String>` — Filter companies that have an entitlement (plan entitlement or company override) for the specified feature ID
    
</dd>
</dl>

<dl>
<dd>

**withoutFeatureOverrideFor:** `Optional<String>` — Filter out companies that have an unexpired company override for the specified feature ID
    
</dd>
</dl>

<dl>
<dd>

**withoutPlan:** `Optional<Boolean>` — Filter out companies that have a plan
    
</dd>
</dl>

<dl>
<dd>

**withoutSubscription:** `Optional<Boolean>` — Filter out companies that have a subscription
    
</dd>
</dl>

<dl>
<dd>

**withSubscription:** `Optional<Boolean>` — Filter companies that have a subscription
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.upsertCompany(request) -> UpsertCompanyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().upsertCompany(
    UpsertCompanyRequestBody
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `UpsertCompanyRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getCompany(companyId) -> GetCompanyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getCompany("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.deleteCompany(companyId) -> DeleteCompanyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().deleteCompany(
    "company_id",
    DeleteCompanyRequest
        .builder()
        .cancelSubscription(true)
        .prorate(true)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**cancelSubscription:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**prorate:** `Optional<Boolean>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getCompanyInferenceCost(companyId) -> GetCompanyInferenceCostResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getCompanyInferenceCost(
    "company_id",
    GetCompanyInferenceCostRequest
        .builder()
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the window (exclusive). Pass together with start_time; when both are omitted, the company's current billing period is used
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the window (inclusive). Pass together with end_time; when both are omitted, the company's current billing period is used
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getCompanyInferenceUsage(companyId) -> GetCompanyInferenceUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getCompanyInferenceUsage(
    "company_id",
    GetCompanyInferenceUsageRequest
        .builder()
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .eventSubtype("event_subtype")
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the window (exclusive). Pass together with start_time; when both are omitted, the company's current billing period is used
    
</dd>
</dl>

<dl>
<dd>

**eventSubtype:** `Optional<String>` — The inference event label to read, as set on an inference feature's event_subtype. Omit to read every label together
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the window (inclusive). Pass together with end_time; when both are omitted, the company's current billing period is used
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.setCompanyParent(companyId, request) -> SetCompanyParentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().setCompanyParent(
    "company_id",
    SetCompanyParentRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**parentCompanyId:** `Optional<String>` — The ID of the parent company (starts with comp_). Send this or parent_keys.
    
</dd>
</dl>

<dl>
<dd>

**parentKeys:** `Optional<Map<String, String>>` — Keys that identify the parent company. Send this or parent_company_id.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.clearCompanyParent(companyId) -> ClearCompanyParentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().clearCompanyParent("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.countCompanies() -> CountCompaniesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().countCompanies(
    CountCompaniesRequest
        .builder()
        .creditTypeIds(
            Arrays.asList("credit_type_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .planIds(
            Arrays.asList("plan_ids")
        )
        .planVersionIds(
            Arrays.asList("plan_version_ids")
        )
        .subscriptionStatuses(
            Arrays.asList(SubscriptionStatus.ACTIVE)
        )
        .subscriptionTypes(
            Arrays.asList(SubscriptionType.FREE)
        )
        .cancelAtPeriodEnd(true)
        .companyType("company_type")
        .excludeChildren(true)
        .hasScheduledDowngrade(true)
        .monetizedSubscriptions(true)
        .parentId("parent_id")
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .planVersionUnpublished(true)
        .q("q")
        .sortOrderColumn("sort_order_column")
        .sortOrderDirection(SortDirection.ASC)
        .withEntitlementFor("with_entitlement_for")
        .withoutFeatureOverrideFor("without_feature_override_for")
        .withoutPlan(true)
        .withoutSubscription(true)
        .withSubscription(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**cancelAtPeriodEnd:** `Optional<Boolean>` — If true, filter companies with an active subscription that is set to cancel at the end of the current period; if false, filter companies without one
    
</dd>
</dl>

<dl>
<dd>

**companyType:** `Optional<String>` — Filter companies by their type label
    
</dd>
</dl>

<dl>
<dd>

**creditTypeIds:** `Optional<String>` — Filter companies by one or more credit type IDs (each ID starts with bcrd_)
    
</dd>
</dl>

<dl>
<dd>

**excludeChildren:** `Optional<Boolean>` — If true, leave out companies that have a parent. Ignored when parent_id or ids is set.
    
</dd>
</dl>

<dl>
<dd>

**hasScheduledDowngrade:** `Optional<Boolean>` — If true, filter companies that have a pending scheduled downgrade; if false, filter companies that do not
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter companies by multiple company IDs (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**monetizedSubscriptions:** `Optional<Boolean>` — Filter companies that have monetized subscriptions
    
</dd>
</dl>

<dl>
<dd>

**parentId:** `Optional<String>` — Filter to the children of this company (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` — Filter companies by plan ID (starts with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planIds:** `Optional<String>` — Filter companies by one or more plan IDs (each ID starts with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter companies by plan version ID (starts with plvr_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionIds:** `Optional<String>` — Filter companies by one or more plan version IDs (each ID starts with plvr_). Takes precedence over plan_version_id when set.
    
</dd>
</dl>

<dl>
<dd>

**planVersionUnpublished:** `Optional<Boolean>` — Filter companies assigned to a plan version that is no longer published, meaning the plan has since moved on to a newer version
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for companies by name, keys or string traits
    
</dd>
</dl>

<dl>
<dd>

**sortOrderColumn:** `Optional<String>` — Column to sort by (e.g. name, created_at, last_seen_at)
    
</dd>
</dl>

<dl>
<dd>

**sortOrderDirection:** `Optional<SortDirection>` — Direction to sort by (asc or desc)
    
</dd>
</dl>

<dl>
<dd>

**subscriptionStatuses:** `Optional<SubscriptionStatus>` — Filter companies by one or more subscription statuses
    
</dd>
</dl>

<dl>
<dd>

**subscriptionTypes:** `Optional<SubscriptionType>` — Filter companies by one or more subscription types
    
</dd>
</dl>

<dl>
<dd>

**withEntitlementFor:** `Optional<String>` — Filter companies that have an entitlement (plan entitlement or company override) for the specified feature ID
    
</dd>
</dl>

<dl>
<dd>

**withoutFeatureOverrideFor:** `Optional<String>` — Filter out companies that have an unexpired company override for the specified feature ID
    
</dd>
</dl>

<dl>
<dd>

**withoutPlan:** `Optional<Boolean>` — Filter out companies that have a plan
    
</dd>
</dl>

<dl>
<dd>

**withoutSubscription:** `Optional<Boolean>` — Filter out companies that have a subscription
    
</dd>
</dl>

<dl>
<dd>

**withSubscription:** `Optional<Boolean>` — Filter companies that have a subscription
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.createCompany(request) -> CreateCompanyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().createCompany(
    UpsertCompanyRequestBody
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `UpsertCompanyRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.deleteCompanyByKeys(request) -> DeleteCompanyByKeysResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().deleteCompanyByKeys(
    KeysRequestBody
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `KeysRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.lookupCompany() -> LookupCompanyResponse</code></summary>
<dl>
<dd>

#### 📝 Description

<dl>
<dd>

<dl>
<dd>

Company lookup is determined to resolve a company from its keys, similar to how many of our other apis work. 
The following approaches will all work to resolve a company and any of them are appropriate:
1. `/companies/lookup?keys={"foo": "bar", "fizz": "buzz"}`
2. `/companies/lookup?keys[foo]=bar&keys[fizz]=buzz`
2. `/companies/lookup?foo=bar&fizz=buzz`
</dd>
</dl>
</dd>
</dl>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().lookupCompany(
    LookupCompanyRequest
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("keys", "keys");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**keys:** `Map<String, String>` — Key/value pairs
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getCompanyBillingEntity() -> GetCompanyBillingEntityResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getCompanyBillingEntity(
    GetCompanyBillingEntityRequest
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getBillingEntitySettings(companyId) -> GetBillingEntitySettingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getBillingEntitySettings("company_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.updateBillingEntitySettings(companyId, request) -> UpdateBillingEntitySettingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().updateBillingEntitySettings(
    "company_id",
    UpdateBillingEntitySettingsRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**childrenMayChangePlan:** `Optional<Boolean>` — Whether the companies this company pays for may change their own plan and add-ons in components. The change is billed to this company. When false, they may only cancel.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getBillingEntityChildSubscriptions() -> GetBillingEntityChildSubscriptionsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getBillingEntityChildSubscriptions(
    GetBillingEntityChildSubscriptionsRequest
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.listCompanyMemberships() -> ListCompanyMembershipsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().listCompanyMemberships(
    ListCompanyMembershipsRequest
        .builder()
        .companyId("company_id")
        .userId("user_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**userId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getOrCreateCompanyMembership(request) -> GetOrCreateCompanyMembershipResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getOrCreateCompanyMembership(
    GetOrCreateCompanyMembershipRequestBody
        .builder()
        .companyId("company_id")
        .userId("user_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**userId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.deleteCompanyMembership(companyMembershipId) -> DeleteCompanyMembershipResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().deleteCompanyMembership("company_membership_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyMembershipId:** `String` — company_membership_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getActiveCompanySubscription() -> GetActiveCompanySubscriptionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getActiveCompanySubscription(
    GetActiveCompanySubscriptionRequest
        .builder()
        .companyIds(
            Arrays.asList("company_ids")
        )
        .companyId("company_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.upsertCompanyTrait(request) -> UpsertCompanyTraitResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().upsertCompanyTrait(
    UpsertTraitRequestBody
        .builder()
        .trait("trait")
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `UpsertTraitRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.listEntityKeyDefinitions() -> ListEntityKeyDefinitionsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().listEntityKeyDefinitions(
    ListEntityKeyDefinitionsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .entityType(EntityType.COMPANY)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityType:** `Optional<EntityType>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.deleteEntityKeyDefinition(entityKeyDefinitionId) -> DeleteEntityKeyDefinitionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().deleteEntityKeyDefinition("entity_key_definition_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityKeyDefinitionId:** `String` — entity_key_definition_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.countEntityKeyDefinitions() -> CountEntityKeyDefinitionsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().countEntityKeyDefinitions(
    CountEntityKeyDefinitionsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .entityType(EntityType.COMPANY)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityType:** `Optional<EntityType>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.countEntityKeys() -> CountEntityKeysResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().countEntityKeys(
    CountEntityKeysRequest
        .builder()
        .definitionId("definition_id")
        .entityType(EntityType.COMPANY)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**definitionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**entityType:** `Optional<EntityType>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.listEntityTraitDefinitions() -> ListEntityTraitDefinitionsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().listEntityTraitDefinitions(
    ListEntityTraitDefinitionsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .traitTypes(
            Arrays.asList(TraitType.BOOLEAN)
        )
        .entityType(EntityType.COMPANY)
        .q("q")
        .traitType(TraitType.BOOLEAN)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityType:** `Optional<EntityType>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitType:** `Optional<TraitType>` 
    
</dd>
</dl>

<dl>
<dd>

**traitTypes:** `Optional<TraitType>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getOrCreateEntityTraitDefinition(request) -> GetOrCreateEntityTraitDefinitionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getOrCreateEntityTraitDefinition(
    CreateEntityTraitDefinitionRequestBody
        .builder()
        .entityType(EntityType.COMPANY)
        .traitType(TraitType.BOOLEAN)
        .hierarchy(
            Arrays.asList("hierarchy")
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**displayName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**entityType:** `EntityType` 
    
</dd>
</dl>

<dl>
<dd>

**hierarchy:** `List<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitType:** `TraitType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getEntityTraitDefinition(entityTraitDefinitionId) -> GetEntityTraitDefinitionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getEntityTraitDefinition("entity_trait_definition_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityTraitDefinitionId:** `String` — entity_trait_definition_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.updateEntityTraitDefinition(entityTraitDefinitionId, request) -> UpdateEntityTraitDefinitionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().updateEntityTraitDefinition(
    "entity_trait_definition_id",
    UpdateEntityTraitDefinitionRequestBody
        .builder()
        .traitType(TraitType.BOOLEAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityTraitDefinitionId:** `String` — entity_trait_definition_id
    
</dd>
</dl>

<dl>
<dd>

**displayName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitType:** `TraitType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.deleteEntityTraitDefinition(entityTraitDefinitionId) -> DeleteEntityTraitDefinitionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().deleteEntityTraitDefinition("entity_trait_definition_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityTraitDefinitionId:** `String` — entity_trait_definition_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getEntityTraitDefinitionUsage(entityTraitDefinitionId) -> GetEntityTraitDefinitionUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getEntityTraitDefinitionUsage("entity_trait_definition_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityTraitDefinitionId:** `String` — entity_trait_definition_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.countEntityTraitDefinitions() -> CountEntityTraitDefinitionsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().countEntityTraitDefinitions(
    CountEntityTraitDefinitionsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .traitTypes(
            Arrays.asList(TraitType.BOOLEAN)
        )
        .entityType(EntityType.COMPANY)
        .q("q")
        .traitType(TraitType.BOOLEAN)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**entityType:** `Optional<EntityType>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitType:** `Optional<TraitType>` 
    
</dd>
</dl>

<dl>
<dd>

**traitTypes:** `Optional<TraitType>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getEntityTraitValues() -> GetEntityTraitValuesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getEntityTraitValues(
    GetEntityTraitValuesRequest
        .builder()
        .definitionId("definition_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**definitionId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.countEntityTraits() -> CountEntityTraitsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().countEntityTraits(
    CountEntityTraitsRequest
        .builder()
        .definitionId("definition_id")
        .entityType(EntityType.COMPANY)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**definitionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**entityType:** `Optional<EntityType>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.listPlanChanges() -> ListPlanChangesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().listPlanChanges(
    ListPlanChangesRequest
        .builder()
        .companyIds(
            Arrays.asList("company_ids")
        )
        .action(PlanChangeAction.ACCESS_REINSTATED)
        .basePlanAction(PlanChangeBasePlanAction.FALLBACK)
        .companyId("company_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**action:** `Optional<PlanChangeAction>` 
    
</dd>
</dl>

<dl>
<dd>

**basePlanAction:** `Optional<PlanChangeBasePlanAction>` 
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getPlanChange(planChangeId) -> GetPlanChangeResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getPlanChange("plan_change_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planChangeId:** `String` — plan_change_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.listPlanTraits() -> ListPlanTraitsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().listPlanTraits(
    ListPlanTraitsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .traitIds(
            Arrays.asList("trait_ids")
        )
        .planId("plan_id")
        .traitId("trait_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getPlanTrait(planTraitId) -> GetPlanTraitResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getPlanTrait("plan_trait_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planTraitId:** `String` — plan_trait_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.updatePlanTraitsBulk(request) -> UpdatePlanTraitsBulkResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().updatePlanTraitsBulk(
    UpdatePlanTraitBulkRequestBody
        .builder()
        .applyToExistingCompanies(true)
        .planId("plan_id")
        .traits(
            Arrays.asList(
                UpdatePlanTraitTraitRequestBody
                    .builder()
                    .traitId("trait_id")
                    .traitValue("trait_value")
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**applyToExistingCompanies:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**traits:** `List<UpdatePlanTraitTraitRequestBody>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.countPlanTraits() -> CountPlanTraitsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().countPlanTraits(
    CountPlanTraitsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .traitIds(
            Arrays.asList("trait_ids")
        )
        .planId("plan_id")
        .traitId("trait_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.upsertUserTrait(request) -> UpsertUserTraitResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().upsertUserTrait(
    UpsertTraitRequestBody
        .builder()
        .trait("trait")
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `UpsertTraitRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.listUsers() -> ListUsersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().listUsers(
    ListUsersRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .companyId("company_id")
        .planId("plan_id")
        .q("q")
        .sortOrderColumn("sort_order_column")
        .sortOrderDirection(SortDirection.ASC)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` — Filter users by company ID (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter users by multiple user IDs (starts with user_)
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` — Filter users by plan ID (starts with plan_)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for users by name, keys or string traits
    
</dd>
</dl>

<dl>
<dd>

**sortOrderColumn:** `Optional<String>` — Column to sort by (e.g. name, created_at, last_seen_at)
    
</dd>
</dl>

<dl>
<dd>

**sortOrderDirection:** `Optional<SortDirection>` — Direction to sort by (asc or desc)
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.upsertUser(request) -> UpsertUserResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().upsertUser(
    UpsertUserRequestBody
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `UpsertUserRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.getUser(userId) -> GetUserResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().getUser("user_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**userId:** `String` — user_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.deleteUser(userId) -> DeleteUserResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().deleteUser("user_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**userId:** `String` — user_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.countUsers() -> CountUsersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().countUsers(
    CountUsersRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .companyId("company_id")
        .planId("plan_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` — Filter users by company ID (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter users by multiple user IDs (starts with user_)
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` — Filter users by plan ID (starts with plan_)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for users by name, keys or string traits
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.createUser(request) -> CreateUserResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().createUser(
    UpsertUserRequestBody
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `UpsertUserRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.deleteUserByKeys(request) -> DeleteUserByKeysResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().deleteUserByKeys(
    KeysRequestBody
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `KeysRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.companies.lookupUser() -> LookupUserResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.companies().lookupUser(
    LookupUserRequest
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("keys", "keys");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**keys:** `Map<String, String>` — Key/value pairs
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## entitlements
<details><summary><code>client.entitlements.listCompanyOverrides() -> ListCompanyOverridesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listCompanyOverrides(
    ListCompanyOverridesRequest
        .builder()
        .companyIds(
            Arrays.asList("company_ids")
        )
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .companyId("company_id")
        .featureId("feature_id")
        .withoutExpired(true)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` — Filter company overrides by a single company ID (starting with comp_)
    
</dd>
</dl>

<dl>
<dd>

**companyIds:** `Optional<String>` — Filter company overrides by multiple company IDs (starting with comp_)
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `Optional<String>` — Filter company overrides by a single feature ID (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**featureIds:** `Optional<String>` — Filter company overrides by multiple feature IDs (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter company overrides by multiple company override IDs (starting with cmov_)
    
</dd>
</dl>

<dl>
<dd>

**withoutExpired:** `Optional<Boolean>` — Filter company overrides by whether they have not expired
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for company overrides by feature or company name
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.createCompanyOverride(request) -> CreateCompanyOverrideResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().createCompanyOverride(
    CreateCompanyOverrideRequestBody
        .builder()
        .companyId("company_id")
        .featureId("feature_id")
        .valueType(EntitlementValueType.BOOLEAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**creditConsumptionRate:** `Optional<Double>` 
    
</dd>
</dl>

<dl>
<dd>

**expirationDate:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriod:** `Optional<MetricPeriod>` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriodMonthReset:** `Optional<MetricPeriodMonthReset>` 
    
</dd>
</dl>

<dl>
<dd>

**modelRates:** `Optional<List<CreditModelRate>>` — Per-model rate overrides for inference features, keyed by provider and model. Each entry is a complete rate card: its consumption_rate and quantity_rates replace the entitlement's credit_consumption_rate and quantity_rates for events from that provider and model. An event matches an entry by exact model name first, then by its model name without a trailing snapshot date (claude-sonnet-4-5-20250929 matches claude-sonnet-4-5). Models with no entry burn at the entitlement's own rates. Omit to leave the overrides as they are; send null to clear them.
    
</dd>
</dl>

<dl>
<dd>

**note:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quantityRates:** `Optional<Map<String, Double>>` — Credits per unit of the quantity (per token for inference features), keyed by quantity key. Inference features may price input_tokens, output_tokens, cached_input_tokens, cache_creation_input_tokens and reasoning_tokens; reasoning_tokens is priced on top of output_tokens, so leave its rate at zero for providers that count reasoning inside output. Omit to leave the schedule as it is; send null to clear it.
    
</dd>
</dl>

<dl>
<dd>

**valueBool:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**valueCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueNumeric:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**valueTraitId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueType:** `EntitlementValueType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.getCompanyOverride(companyOverrideId) -> GetCompanyOverrideResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().getCompanyOverride("company_override_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyOverrideId:** `String` — company_override_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.updateCompanyOverride(companyOverrideId, request) -> UpdateCompanyOverrideResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().updateCompanyOverride(
    "company_override_id",
    UpdateCompanyOverrideRequestBody
        .builder()
        .valueType(EntitlementValueType.BOOLEAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyOverrideId:** `String` — company_override_id
    
</dd>
</dl>

<dl>
<dd>

**creditConsumptionRate:** `Optional<Double>` 
    
</dd>
</dl>

<dl>
<dd>

**expirationDate:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriod:** `Optional<MetricPeriod>` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriodMonthReset:** `Optional<MetricPeriodMonthReset>` 
    
</dd>
</dl>

<dl>
<dd>

**modelRates:** `Optional<List<CreditModelRate>>` — Per-model rate overrides for inference features, keyed by provider and model. Each entry is a complete rate card: its consumption_rate and quantity_rates replace the entitlement's credit_consumption_rate and quantity_rates for events from that provider and model. An event matches an entry by exact model name first, then by its model name without a trailing snapshot date (claude-sonnet-4-5-20250929 matches claude-sonnet-4-5). Models with no entry burn at the entitlement's own rates. Omit to leave the overrides as they are; send null to clear them.
    
</dd>
</dl>

<dl>
<dd>

**note:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quantityRates:** `Optional<Map<String, Double>>` — Credits per unit of the quantity (per token for inference features), keyed by quantity key. Inference features may price input_tokens, output_tokens, cached_input_tokens, cache_creation_input_tokens and reasoning_tokens; reasoning_tokens is priced on top of output_tokens, so leave its rate at zero for providers that count reasoning inside output. Omit to leave the schedule as it is; send null to clear it.
    
</dd>
</dl>

<dl>
<dd>

**valueBool:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**valueCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueNumeric:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**valueTraitId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueType:** `EntitlementValueType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.deleteCompanyOverride(companyOverrideId) -> DeleteCompanyOverrideResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().deleteCompanyOverride("company_override_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyOverrideId:** `String` — company_override_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.countCompanyOverrides() -> CountCompanyOverridesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().countCompanyOverrides(
    CountCompanyOverridesRequest
        .builder()
        .companyIds(
            Arrays.asList("company_ids")
        )
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .companyId("company_id")
        .featureId("feature_id")
        .withoutExpired(true)
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` — Filter company overrides by a single company ID (starting with comp_)
    
</dd>
</dl>

<dl>
<dd>

**companyIds:** `Optional<String>` — Filter company overrides by multiple company IDs (starting with comp_)
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `Optional<String>` — Filter company overrides by a single feature ID (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**featureIds:** `Optional<String>` — Filter company overrides by multiple feature IDs (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter company overrides by multiple company override IDs (starting with cmov_)
    
</dd>
</dl>

<dl>
<dd>

**withoutExpired:** `Optional<Boolean>` — Filter company overrides by whether they have not expired
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for company overrides by feature or company name
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.listFeatureCompanies() -> ListFeatureCompaniesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listFeatureCompanies(
    ListFeatureCompaniesRequest
        .builder()
        .featureId("feature_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.countFeatureCompanies() -> CountFeatureCompaniesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().countFeatureCompanies(
    CountFeatureCompaniesRequest
        .builder()
        .featureId("feature_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.listFeatureUsage() -> ListFeatureUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listFeatureUsage(
    ListFeatureUsageRequest
        .builder()
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .companyId("company_id")
        .includeUsageAggregation(true)
        .managedBy(BillingProviderType.METRONOME)
        .q("q")
        .withoutNegativeEntitlements(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyKeys:** `Optional<Map<String, String>>` 
    
</dd>
</dl>

<dl>
<dd>

**featureIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**includeUsageAggregation:** `Optional<Boolean>` — Include time-bucketed usage aggregation (today, this week, this month, billing period) for credit-based entitlements. Defaults to false for performance.
    
</dd>
</dl>

<dl>
<dd>

**managedBy:** `Optional<BillingProviderType>` — Filter for features managed by a billing provider, or by Schematic (no billing provider)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**withoutNegativeEntitlements:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.listFeatureUsageByChildren() -> ListFeatureUsageByChildrenResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listFeatureUsageByChildren(
    ListFeatureUsageByChildrenRequest
        .builder()
        .parentId("parent_id")
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**parentId:** `String` — The parent company whose children to list usage for (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for features by name
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.countFeatureUsageByChildren() -> CountFeatureUsageByChildrenResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().countFeatureUsageByChildren(
    CountFeatureUsageByChildrenRequest
        .builder()
        .parentId("parent_id")
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**parentId:** `String` — The parent company whose children to list usage for (starts with comp_)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for features by name
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.listFeatureUsageHistory() -> ListFeatureUsageHistoryResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listFeatureUsageHistory(
    ListFeatureUsageHistoryRequest
        .builder()
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .companyIds(
            Arrays.asList("company_ids")
        )
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .granularity(TimeSeriesGranularity.DAILY)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyIds:** `Optional<String>` — Restrict to these company IDs; omit for every company in the environment
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `OffsetDateTime` — Exclusive end of the window; must fall on an hour boundary
    
</dd>
</dl>

<dl>
<dd>

**featureIds:** `Optional<String>` — Restrict to these event features; omit for every event feature in the environment. Where several features measure the same event, each is reported separately and a page may carry more rows than the requested limit
    
</dd>
</dl>

<dl>
<dd>

**granularity:** `Optional<TimeSeriesGranularity>` — Bucket the window; omit for a single total per company and feature
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `OffsetDateTime` — Inclusive start of the window; must fall on an hour boundary
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.getFeatureUsageTimeSeries() -> GetFeatureUsageTimeSeriesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().getFeatureUsageTimeSeries(
    GetFeatureUsageTimeSeriesRequest
        .builder()
        .companyId("company_id")
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .featureId("feature_id")
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .granularity(TimeSeriesGranularity.DAILY)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `OffsetDateTime` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**granularity:** `Optional<TimeSeriesGranularity>` 
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `OffsetDateTime` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.countFeatureUsage() -> CountFeatureUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().countFeatureUsage(
    CountFeatureUsageRequest
        .builder()
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .companyId("company_id")
        .includeUsageAggregation(true)
        .managedBy(BillingProviderType.METRONOME)
        .q("q")
        .withoutNegativeEntitlements(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyKeys:** `Optional<Map<String, String>>` 
    
</dd>
</dl>

<dl>
<dd>

**featureIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**includeUsageAggregation:** `Optional<Boolean>` — Include time-bucketed usage aggregation (today, this week, this month, billing period) for credit-based entitlements. Defaults to false for performance.
    
</dd>
</dl>

<dl>
<dd>

**managedBy:** `Optional<BillingProviderType>` — Filter for features managed by a billing provider, or by Schematic (no billing provider)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**withoutNegativeEntitlements:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.listFeatureUsers() -> ListFeatureUsersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listFeatureUsers(
    ListFeatureUsersRequest
        .builder()
        .featureId("feature_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.countFeatureUsers() -> CountFeatureUsersResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().countFeatureUsers(
    CountFeatureUsersRequest
        .builder()
        .featureId("feature_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.listPlanEntitlements() -> ListPlanEntitlementsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listPlanEntitlements(
    ListPlanEntitlementsRequest
        .builder()
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .planIds(
            Arrays.asList("plan_ids")
        )
        .planVersionIds(
            Arrays.asList("plan_version_ids")
        )
        .featureId("feature_id")
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .q("q")
        .withMeteredProducts(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `Optional<String>` — Filter plan entitlements by a single feature ID (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**featureIds:** `Optional<String>` — Filter plan entitlements by multiple feature IDs (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter plan entitlements by multiple plan entitlement IDs (starting with pltl_)
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` — Filter plan entitlements by a single plan ID (starting with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planIds:** `Optional<String>` — Filter plan entitlements by multiple plan IDs (starting with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter plan entitlements by a single plan version ID (starting with plvr_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionIds:** `Optional<String>` — Filter plan entitlements by multiple plan version IDs (starting with plvr_)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for plan entitlements by feature or company name
    
</dd>
</dl>

<dl>
<dd>

**withMeteredProducts:** `Optional<Boolean>` — Filter plan entitlements only with metered products
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.createPlanEntitlement(request) -> CreatePlanEntitlementResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().createPlanEntitlement(
    CreatePlanEntitlementRequestBody
        .builder()
        .featureId("feature_id")
        .planId("plan_id")
        .valueType(EntitlementValueType.BOOLEAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProductId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**billingThreshold:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**creditConsumptionRate:** `Optional<Double>` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` 
    
</dd>
</dl>

<dl>
<dd>

**currencyPrices:** `Optional<List<CurrencyPriceRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriod:** `Optional<MetricPeriod>` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriodMonthReset:** `Optional<MetricPeriodMonthReset>` 
    
</dd>
</dl>

<dl>
<dd>

**modelRates:** `Optional<List<CreditModelRate>>` — Per-model rate overrides for inference features, keyed by provider and model. Each entry is a complete rate card: its consumption_rate and quantity_rates replace the entitlement's credit_consumption_rate and quantity_rates for events from that provider and model. An event matches an entry by exact model name first, then by its model name without a trailing snapshot date (claude-sonnet-4-5-20250929 matches claude-sonnet-4-5). Models with no entry burn at the entitlement's own rates. Omit to leave the overrides as they are; send null to clear them.
    
</dd>
</dl>

<dl>
<dd>

**monthlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**overageBillingCadence:** `Optional<BillingArrearsCadence>` — How often overage charges are assessed and invoiced. Defaults to end_of_billing_period, where the billing provider aggregates usage over the subscription's own period and bills it at period end. A monthly allowance on a plan with a quarterly or yearly price is billed monthly instead, because the provider would apply one allowance to the whole period; an allowance that resets daily or weekly is refused when Stripe bills the overage. Set to monthly or quarterly to have overage assessed each month or quarter and billed on its own invoice, so an annual plan bills overage before renewal. A quarter charges each month's usage against that month's allowance. Only applies to overage price behavior.
    
</dd>
</dl>

<dl>
<dd>

**overageBillingProductId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**overageInvoiceAnchor:** `Optional<BillingArrearsAnchor>` — Which boundary closes a monthly or quarterly overage window: the subscription's own recurrence (billing_period_start) or the calendar month (month_end). Quarterly windows run in three-month blocks from the billing period start, held to the subscription's own period, or in calendar quarters at month_end. Only applies when overage_billing_cadence is monthly or quarterly, and must match metric_period_month_reset so each window closes when the allowance resets: billing_period_start for billing_cycle, month_end for first_of_month. Defaults to the anchor that matches the reset.
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**priceBehavior:** `Optional<EntitlementPriceBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**priceTiers:** `Optional<List<CreatePriceTierRequestBody>>` — Use MonthlyPriceTiers or YearlyPriceTiers instead
    
</dd>
</dl>

<dl>
<dd>

**quantityRates:** `Optional<Map<String, Double>>` — Credits per unit of the quantity (per token for inference features), keyed by quantity key. Inference features may price input_tokens, output_tokens, cached_input_tokens, cache_creation_input_tokens and reasoning_tokens; reasoning_tokens is priced on top of output_tokens, so leave its rate at zero for providers that count reasoning inside output. Omit to leave the schedule as it is; send null to clear it.
    
</dd>
</dl>

<dl>
<dd>

**quarterlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**softLimit:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**tierMode:** `Optional<BillingTiersMode>` 
    
</dd>
</dl>

<dl>
<dd>

**usageQuantity:** `Optional<Long>` — The committed unit quantity for this entitlement. For custom plans this is the minimum the company is contractually committed to: the company can buy more, and finalizing a new plan version sets the subscription quantity to the larger of this value and what the subscription already holds. For standard plans it is the quantity pre-filled when subscribing. Only applies to pay-in-advance entitlements.
    
</dd>
</dl>

<dl>
<dd>

**valueBool:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**valueCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueNumeric:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**valueTraitId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueType:** `EntitlementValueType` 
    
</dd>
</dl>

<dl>
<dd>

**warningTiers:** `Optional<List<WarningTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.getPlanEntitlement(planEntitlementId) -> GetPlanEntitlementResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().getPlanEntitlement("plan_entitlement_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planEntitlementId:** `String` — plan_entitlement_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.updatePlanEntitlement(planEntitlementId, request) -> UpdatePlanEntitlementResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().updatePlanEntitlement(
    "plan_entitlement_id",
    UpdatePlanEntitlementRequestBody
        .builder()
        .valueType(EntitlementValueType.BOOLEAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planEntitlementId:** `String` — plan_entitlement_id
    
</dd>
</dl>

<dl>
<dd>

**billingProductId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**billingThreshold:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**creditConsumptionRate:** `Optional<Double>` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` 
    
</dd>
</dl>

<dl>
<dd>

**currencyPrices:** `Optional<List<CurrencyPriceRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriod:** `Optional<MetricPeriod>` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriodMonthReset:** `Optional<MetricPeriodMonthReset>` 
    
</dd>
</dl>

<dl>
<dd>

**modelRates:** `Optional<List<CreditModelRate>>` — Per-model rate overrides for inference features, keyed by provider and model. Each entry is a complete rate card: its consumption_rate and quantity_rates replace the entitlement's credit_consumption_rate and quantity_rates for events from that provider and model. An event matches an entry by exact model name first, then by its model name without a trailing snapshot date (claude-sonnet-4-5-20250929 matches claude-sonnet-4-5). Models with no entry burn at the entitlement's own rates. Omit to leave the overrides as they are; send null to clear them.
    
</dd>
</dl>

<dl>
<dd>

**monthlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**overageBillingCadence:** `Optional<BillingArrearsCadence>` — How often overage charges are assessed and invoiced. Defaults to end_of_billing_period, where the billing provider aggregates usage over the subscription's own period and bills it at period end. A monthly allowance on a plan with a quarterly or yearly price is billed monthly instead, because the provider would apply one allowance to the whole period; an allowance that resets daily or weekly is refused when Stripe bills the overage. Set to monthly or quarterly to have overage assessed each month or quarter and billed on its own invoice, so an annual plan bills overage before renewal. A quarter charges each month's usage against that month's allowance. Only applies to overage price behavior.
    
</dd>
</dl>

<dl>
<dd>

**overageBillingProductId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**overageInvoiceAnchor:** `Optional<BillingArrearsAnchor>` — Which boundary closes a monthly or quarterly overage window: the subscription's own recurrence (billing_period_start) or the calendar month (month_end). Quarterly windows run in three-month blocks from the billing period start, held to the subscription's own period, or in calendar quarters at month_end. Only applies when overage_billing_cadence is monthly or quarterly, and must match metric_period_month_reset so each window closes when the allowance resets: billing_period_start for billing_cycle, month_end for first_of_month. Defaults to the anchor that matches the reset.
    
</dd>
</dl>

<dl>
<dd>

**priceBehavior:** `Optional<EntitlementPriceBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**priceTiers:** `Optional<List<CreatePriceTierRequestBody>>` — Use MonthlyPriceTiers or YearlyPriceTiers instead
    
</dd>
</dl>

<dl>
<dd>

**quantityRates:** `Optional<Map<String, Double>>` — Credits per unit of the quantity (per token for inference features), keyed by quantity key. Inference features may price input_tokens, output_tokens, cached_input_tokens, cache_creation_input_tokens and reasoning_tokens; reasoning_tokens is priced on top of output_tokens, so leave its rate at zero for providers that count reasoning inside output. Omit to leave the schedule as it is; send null to clear it.
    
</dd>
</dl>

<dl>
<dd>

**quarterlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**softLimit:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**tierMode:** `Optional<BillingTiersMode>` 
    
</dd>
</dl>

<dl>
<dd>

**usageQuantity:** `Optional<Long>` — The committed unit quantity for this entitlement. For custom plans this is the minimum the company is contractually committed to: the company can buy more, and finalizing a new plan version sets the subscription quantity to the larger of this value and what the subscription already holds. For standard plans it is the quantity pre-filled when subscribing. Only applies to pay-in-advance entitlements.
    
</dd>
</dl>

<dl>
<dd>

**valueBool:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**valueCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueNumeric:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**valueTraitId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueType:** `EntitlementValueType` 
    
</dd>
</dl>

<dl>
<dd>

**warningTiers:** `Optional<List<WarningTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.deletePlanEntitlement(planEntitlementId) -> DeletePlanEntitlementResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().deletePlanEntitlement("plan_entitlement_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planEntitlementId:** `String` — plan_entitlement_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.upsertPlanEntitlementForBillingProduct(request) -> UpsertPlanEntitlementForBillingProductResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().upsertPlanEntitlementForBillingProduct(
    CreateBillingLinkedPlanEntitlementRequestBody
        .builder()
        .billingProvider(BillingProviderType.METRONOME)
        .externalResourceId("external_resource_id")
        .featureId("feature_id")
        .planId("plan_id")
        .valueType(EntitlementValueType.BOOLEAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProductId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**billingProvider:** `BillingProviderType` 
    
</dd>
</dl>

<dl>
<dd>

**billingThreshold:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**creditConsumptionRate:** `Optional<Double>` 
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` 
    
</dd>
</dl>

<dl>
<dd>

**currencyPrices:** `Optional<List<CurrencyPriceRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**externalResourceId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriod:** `Optional<MetricPeriod>` 
    
</dd>
</dl>

<dl>
<dd>

**metricPeriodMonthReset:** `Optional<MetricPeriodMonthReset>` 
    
</dd>
</dl>

<dl>
<dd>

**modelRates:** `Optional<List<CreditModelRate>>` — Per-model rate overrides for inference features, keyed by provider and model. Each entry is a complete rate card: its consumption_rate and quantity_rates replace the entitlement's credit_consumption_rate and quantity_rates for events from that provider and model. An event matches an entry by exact model name first, then by its model name without a trailing snapshot date (claude-sonnet-4-5-20250929 matches claude-sonnet-4-5). Models with no entry burn at the entitlement's own rates. Omit to leave the overrides as they are; send null to clear them.
    
</dd>
</dl>

<dl>
<dd>

**monthlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**monthlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**overageBillingCadence:** `Optional<BillingArrearsCadence>` — How often overage charges are assessed and invoiced. Defaults to end_of_billing_period, where the billing provider aggregates usage over the subscription's own period and bills it at period end. A monthly allowance on a plan with a quarterly or yearly price is billed monthly instead, because the provider would apply one allowance to the whole period; an allowance that resets daily or weekly is refused when Stripe bills the overage. Set to monthly or quarterly to have overage assessed each month or quarter and billed on its own invoice, so an annual plan bills overage before renewal. A quarter charges each month's usage against that month's allowance. Only applies to overage price behavior.
    
</dd>
</dl>

<dl>
<dd>

**overageBillingProductId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**overageInvoiceAnchor:** `Optional<BillingArrearsAnchor>` — Which boundary closes a monthly or quarterly overage window: the subscription's own recurrence (billing_period_start) or the calendar month (month_end). Quarterly windows run in three-month blocks from the billing period start, held to the subscription's own period, or in calendar quarters at month_end. Only applies when overage_billing_cadence is monthly or quarterly, and must match metric_period_month_reset so each window closes when the allowance resets: billing_period_start for billing_cycle, month_end for first_of_month. Defaults to the anchor that matches the reset.
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**priceBehavior:** `Optional<EntitlementPriceBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**priceTiers:** `Optional<List<CreatePriceTierRequestBody>>` — Use MonthlyPriceTiers or YearlyPriceTiers instead
    
</dd>
</dl>

<dl>
<dd>

**quantityRates:** `Optional<Map<String, Double>>` — Credits per unit of the quantity (per token for inference features), keyed by quantity key. Inference features may price input_tokens, output_tokens, cached_input_tokens, cache_creation_input_tokens and reasoning_tokens; reasoning_tokens is priced on top of output_tokens, so leave its rate at zero for providers that count reasoning inside output. Omit to leave the schedule as it is; send null to clear it.
    
</dd>
</dl>

<dl>
<dd>

**quarterlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**quarterlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**softLimit:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**tierMode:** `Optional<BillingTiersMode>` 
    
</dd>
</dl>

<dl>
<dd>

**usageQuantity:** `Optional<Long>` — The committed unit quantity for this entitlement. For custom plans this is the minimum the company is contractually committed to: the company can buy more, and finalizing a new plan version sets the subscription quantity to the larger of this value and what the subscription already holds. For standard plans it is the quantity pre-filled when subscribing. Only applies to pay-in-advance entitlements.
    
</dd>
</dl>

<dl>
<dd>

**valueBool:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**valueCreditId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueNumeric:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**valueTraitId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**valueType:** `EntitlementValueType` 
    
</dd>
</dl>

<dl>
<dd>

**warningTiers:** `Optional<List<WarningTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyMeteredPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyPriceTiers:** `Optional<List<CreatePriceTierRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyUnitPrice:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**yearlyUnitPriceDecimal:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.countPlanEntitlements() -> CountPlanEntitlementsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().countPlanEntitlements(
    CountPlanEntitlementsRequest
        .builder()
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .planIds(
            Arrays.asList("plan_ids")
        )
        .planVersionIds(
            Arrays.asList("plan_version_ids")
        )
        .featureId("feature_id")
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .q("q")
        .withMeteredProducts(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `Optional<String>` — Filter plan entitlements by a single feature ID (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**featureIds:** `Optional<String>` — Filter plan entitlements by multiple feature IDs (starting with feat_)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` — Filter plan entitlements by multiple plan entitlement IDs (starting with pltl_)
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` — Filter plan entitlements by a single plan ID (starting with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planIds:** `Optional<String>` — Filter plan entitlements by multiple plan IDs (starting with plan_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter plan entitlements by a single plan version ID (starting with plvr_)
    
</dd>
</dl>

<dl>
<dd>

**planVersionIds:** `Optional<String>` — Filter plan entitlements by multiple plan version IDs (starting with plvr_)
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for plan entitlements by feature or company name
    
</dd>
</dl>

<dl>
<dd>

**withMeteredProducts:** `Optional<Boolean>` — Filter plan entitlements only with metered products
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.duplicatePlanEntitlements(request) -> DuplicatePlanEntitlementsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().duplicatePlanEntitlements(
    DuplicatePlanEntitlementsRequestBody
        .builder()
        .sourcePlanId("source_plan_id")
        .targetPlanId("target_plan_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**sourcePlanId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**targetPlanId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.getFeatureUsageByCompany() -> GetFeatureUsageByCompanyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().getFeatureUsageByCompany(
    GetFeatureUsageByCompanyRequest
        .builder()
        .keys(
            new HashMap<String, String>() {{
                put("keys", "keys");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**keys:** `Map<String, String>` — Key/value pairs
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.getUserUsageByCompany() -> GetUserUsageByCompanyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().getUserUsageByCompany(
    GetUserUsageByCompanyRequest
        .builder()
        .companyId("company_id")
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .featureId("feature_id")
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — Company to break usage down for
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the usage window (exclusive); defaults to now
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `Optional<String>` — Restrict to a single event-based feature
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the usage window; defaults to 30 days before the end
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.getCompanyUserUsageMetrics() -> GetCompanyUserUsageMetricsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().getCompanyUserUsageMetrics(
    GetCompanyUserUsageMetricsRequest
        .builder()
        .companyId("company_id")
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — Company to list available metrics for
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the usage window (exclusive); defaults to now
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the usage window; defaults to 30 days before the end
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.listCompanyUserUsage() -> ListCompanyUserUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().listCompanyUserUsage(
    ListCompanyUserUsageRequest
        .builder()
        .companyId("company_id")
        .metric(UserUsageMetric.COST)
        .currency(Currency.AED)
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .featureId("feature_id")
        .limit(1000000L)
        .offset(1000000L)
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — Company to break usage down for
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` — Currency to report cost in when metric is cost; defaults to the currency most of the company's priced model calls are in
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the usage window (exclusive); defaults to now
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `Optional<String>` — The event-based feature to break down; required when metric is feature
    
</dd>
</dl>

<dl>
<dd>

**metric:** `UserUsageMetric` — Which metric to break usage down by
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the usage window; defaults to 30 days before the end
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.countCompanyUserUsage() -> CountCompanyUserUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().countCompanyUserUsage(
    CountCompanyUserUsageRequest
        .builder()
        .companyId("company_id")
        .metric(UserUsageMetric.COST)
        .currency(Currency.AED)
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .featureId("feature_id")
        .limit(1000000L)
        .offset(1000000L)
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — Company to break usage down for
    
</dd>
</dl>

<dl>
<dd>

**currency:** `Optional<Currency>` — Currency to report cost in when metric is cost; defaults to the currency most of the company's priced model calls are in
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the usage window (exclusive); defaults to now
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `Optional<String>` — The event-based feature to break down; required when metric is feature
    
</dd>
</dl>

<dl>
<dd>

**metric:** `UserUsageMetric` — Which metric to break usage down by
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the usage window; defaults to 30 days before the end
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.entitlements.getUserUsageDetail() -> GetUserUsageDetailResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.entitlements().getUserUsageDetail(
    GetUserUsageDetailRequest
        .builder()
        .companyId("company_id")
        .userId("user_id")
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — Company the user belongs to
    
</dd>
</dl>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the usage window (exclusive); defaults to now
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the usage window; defaults to 30 days before the end
    
</dd>
</dl>

<dl>
<dd>

**userId:** `String` — User to break usage down for
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## plans
<details><summary><code>client.plans.updateCompanyPlans(companyId, request) -> UpdateCompanyPlansResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().updateCompanyPlans(
    "company_id",
    UpdateCompanyPlansRequestBody
        .builder()
        .addOnIds(
            Arrays.asList("add_on_ids")
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` — company_id
    
</dd>
</dl>

<dl>
<dd>

**addOnIds:** `List<String>` 
    
</dd>
</dl>

<dl>
<dd>

**basePlanId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.listCustomPlanBillings() -> ListCustomPlanBillingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().listCustomPlanBillings(
    ListCustomPlanBillingsRequest
        .builder()
        .planBillingSources(
            Arrays.asList(PlanBillingSource.AMENDMENT)
        )
        .statuses(
            Arrays.asList(CustomPlanBillingStatus.ACTIVE)
        )
        .companyId("company_id")
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .planBillingSource(PlanBillingSource.AMENDMENT)
        .status(CustomPlanBillingStatus.ACTIVE)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` — Filter by company ID
    
</dd>
</dl>

<dl>
<dd>

**planId:** `Optional<String>` — Filter by plan ID
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter by the plan version the billing record was created for
    
</dd>
</dl>

<dl>
<dd>

**planBillingSource:** `Optional<PlanBillingSource>` — Filter by the flow that created the billing record: custom_plan for a first publish, amendment for a republish, manage_plan for a standard plan assigned by invoice. Defaults to custom_plan unless plan_billing_sources is set.
    
</dd>
</dl>

<dl>
<dd>

**planBillingSources:** `Optional<PlanBillingSource>` — Filter by multiple billing sources. Takes precedence over plan_billing_source.
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<CustomPlanBillingStatus>` — Filter by billing status
    
</dd>
</dl>

<dl>
<dd>

**statuses:** `Optional<CustomPlanBillingStatus>` — Filter by multiple billing statuses
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.cancelScheduledCustomPlanBilling(customPlanBillingId, request) -> CancelScheduledCustomPlanBillingResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().cancelScheduledCustomPlanBilling(
    "custom_plan_billing_id",
    new HashMap<String, JsonNode>() {{
        put("key", ObjectMappers.JSON_MAPPER.valueToTree("value"));
    }}
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**customPlanBillingId:** `String` — custom_plan_billing_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `Map<String, Object>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.markCustomPlanBillingPaid(customPlanBillingId, request) -> MarkCustomPlanBillingPaidResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().markCustomPlanBillingPaid(
    "custom_plan_billing_id",
    new HashMap<String, JsonNode>() {{
        put("key", ObjectMappers.JSON_MAPPER.valueToTree("value"));
    }}
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**customPlanBillingId:** `String` — custom_plan_billing_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `Map<String, Object>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.retryCustomPlanBilling(customPlanBillingId, request) -> RetryCustomPlanBillingResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().retryCustomPlanBilling(
    "custom_plan_billing_id",
    RetryCustomPlanBillingRequestBody
        .builder()
        .customerEmail("customer_email")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**customPlanBillingId:** `String` — custom_plan_billing_id
    
</dd>
</dl>

<dl>
<dd>

**activationStrategy:** `Optional<CustomPlanActivationStrategy>` 
    
</dd>
</dl>

<dl>
<dd>

**billingCycleAnchor:** `Optional<OffsetDateTime>` — The date the subscription's billing period renews on. Only honored when the retry creates a subscription.
    
</dd>
</dl>

<dl>
<dd>

**billingStartDate:** `Optional<OffsetDateTime>` — The date the contract term starts. A past date backdates the subscription so the first invoice covers the term from this date to the renewal date. Requires billing_cycle_anchor. When both are omitted, the term pinned at finalize is reissued. Only honored when the retry creates a subscription.
    
</dd>
</dl>

<dl>
<dd>

**customerEmail:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**daysUntilDue:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**endDate:** `Optional<OffsetDateTime>` — When a plan that doesn't renew ends. Moved back to the last renewal on or before it. When omitted, the end date set at finalize is reissued. Only honored when the retry creates a subscription.
    
</dd>
</dl>

<dl>
<dd>

**prorateFirstPeriod:** `Optional<Boolean>` — When true, the partial period between the subscription starting and its renewal date is billed pro rata straight away. When false that period is free and no invoice is raised until the renewal date. Only applies alongside billing_cycle_anchor. Defaults to true.
    
</dd>
</dl>

<dl>
<dd>

**sendInvoice:** `Optional<Boolean>` — Whether Stripe emails the invoice when it is finalized. Defaults to true.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.createCustomPlan(request) -> CreateCustomPlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().createCustomPlan(
    CreateCustomPlanRequestBody
        .builder()
        .companyId("company_id")
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProvider:** `Optional<BillingProviderType>` — Who bills the plan: stripe or schematic. Schematic needs Schematic Billing on, and Stripe needs a Stripe connection that bills. Omit it to bill through the environment's default provider.
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**copiedFromPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**copiedPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**description:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**icon:** `Optional<PlanIcon>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.listPlans() -> ListPlansResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().listPlans(
    ListPlansRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .companyId("company_id")
        .companyScopedOnly(true)
        .excludeCompanyScoped(true)
        .excludeUnused(true)
        .forFallbackPlan(true)
        .forInitialPlan(true)
        .forTrialExpiryPlan(true)
        .hasProductId(true)
        .includeDraftVersions(true)
        .planType(PlanType.PLAN)
        .q("q")
        .scopedToCompanyId("scoped_to_company_id")
        .withEntitlements(true)
        .withPublishedVersion(true)
        .withoutEntitlementForIncludeDrafts(true)
        .withoutEntitlementFor("without_entitlement_for")
        .withoutPaidProductId(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyScopedOnly:** `Optional<Boolean>` — Only return plans that are scoped to a company (custom plans assigned to a company)
    
</dd>
</dl>

<dl>
<dd>

**excludeCompanyScoped:** `Optional<Boolean>` — Exclude plans that are scoped to a company (custom plans assigned to a company)
    
</dd>
</dl>

<dl>
<dd>

**excludeUnused:** `Optional<Boolean>` — Exclude plans that nothing is using: no company is on the plan and it has no draft version
    
</dd>
</dl>

<dl>
<dd>

**forFallbackPlan:** `Optional<Boolean>` — Filter for plans valid as fallback plans (not linked to billing)
    
</dd>
</dl>

<dl>
<dd>

**forInitialPlan:** `Optional<Boolean>` — Filter for plans valid as initial plans (not linked to billing, free, or auto-cancelling trial)
    
</dd>
</dl>

<dl>
<dd>

**forTrialExpiryPlan:** `Optional<Boolean>` — Filter for plans valid as trial expiry plans (not linked to billing or free)
    
</dd>
</dl>

<dl>
<dd>

**hasProductId:** `Optional<Boolean>` — Filter out plans that do not have a billing product ID
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**includeDraftVersions:** `Optional<Boolean>` — Include billing settings from draft versions for plans which have draft version
    
</dd>
</dl>

<dl>
<dd>

**planType:** `Optional<PlanType>` — Filter by plan type
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**scopedToCompanyId:** `Optional<String>` — Filter plans scoped to a specific company (custom plans)
    
</dd>
</dl>

<dl>
<dd>

**withEntitlements:** `Optional<Boolean>` — Include each plan's entitlements in the response
    
</dd>
</dl>

<dl>
<dd>

**withPublishedVersion:** `Optional<Boolean>` — Only return plans that have a published version
    
</dd>
</dl>

<dl>
<dd>

**withoutEntitlementForIncludeDrafts:** `Optional<Boolean>` — With without_entitlement_for, also treat an entitlement on a plan's draft version as existing
    
</dd>
</dl>

<dl>
<dd>

**withoutEntitlementFor:** `Optional<String>` — Filter out plans that already have a plan entitlement for the specified feature ID
    
</dd>
</dl>

<dl>
<dd>

**withoutPaidProductId:** `Optional<Boolean>` — Filter out plans that have a paid billing product ID
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.createPlan(request) -> CreatePlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().createPlan(
    CreatePlanRequestBody
        .builder()
        .name("name")
        .planType(PlanType.PLAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `CreatePlanRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.getPlan(planId) -> GetPlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().getPlan(
    "plan_id",
    GetPlanRequest
        .builder()
        .planVersionId("plan_version_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Fetch billing settings for a specific plan version
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.updatePlan(planId, request) -> UpdatePlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().updatePlan(
    "plan_id",
    UpdatePlanRequestBody
        .builder()
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `UpdatePlanRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.deletePlan(planId) -> DeletePlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().deletePlan("plan_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.upsertBillingProductPlan(planId, request) -> UpsertBillingProductPlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().upsertBillingProductPlan(
    "plan_id",
    UpsertBillingProductRequestBody
        .builder()
        .chargeType(ChargeType.FREE)
        .isTrialable(true)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `UpsertBillingProductRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.upsertPlanForBillingProduct(request) -> UpsertPlanForBillingProductResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().upsertPlanForBillingProduct(
    CreateBillingLinkedPlanRequestBody
        .builder()
        .billingProvider(BillingProviderType.METRONOME)
        .externalResourceId("external_resource_id")
        .name("name")
        .planType(PlanType.PLAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProvider:** `BillingProviderType` 
    
</dd>
</dl>

<dl>
<dd>

**description:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**externalResourceId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**externalResourceVersion:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**icon:** `Optional<PlanIcon>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planType:** `PlanType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.listBillingProductMatchCompanies() -> ListBillingProductMatchCompaniesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().listBillingProductMatchCompanies(
    ListBillingProductMatchCompaniesRequest
        .builder()
        .planId("plan_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — The plan ID to find billing product match companies for
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for companies by name, keys or string traits
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.countBillingProductMatchCompanies() -> CountBillingProductMatchCompaniesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().countBillingProductMatchCompanies(
    CountBillingProductMatchCompaniesRequest
        .builder()
        .planId("plan_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — The plan ID to find billing product match companies for
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search for companies by name, keys or string traits
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.countPlans() -> CountPlansResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().countPlans(
    CountPlansRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .companyId("company_id")
        .companyScopedOnly(true)
        .excludeCompanyScoped(true)
        .excludeUnused(true)
        .forFallbackPlan(true)
        .forInitialPlan(true)
        .forTrialExpiryPlan(true)
        .hasProductId(true)
        .includeDraftVersions(true)
        .planType(PlanType.PLAN)
        .q("q")
        .scopedToCompanyId("scoped_to_company_id")
        .withEntitlements(true)
        .withPublishedVersion(true)
        .withoutEntitlementForIncludeDrafts(true)
        .withoutEntitlementFor("without_entitlement_for")
        .withoutPaidProductId(true)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyScopedOnly:** `Optional<Boolean>` — Only return plans that are scoped to a company (custom plans assigned to a company)
    
</dd>
</dl>

<dl>
<dd>

**excludeCompanyScoped:** `Optional<Boolean>` — Exclude plans that are scoped to a company (custom plans assigned to a company)
    
</dd>
</dl>

<dl>
<dd>

**excludeUnused:** `Optional<Boolean>` — Exclude plans that nothing is using: no company is on the plan and it has no draft version
    
</dd>
</dl>

<dl>
<dd>

**forFallbackPlan:** `Optional<Boolean>` — Filter for plans valid as fallback plans (not linked to billing)
    
</dd>
</dl>

<dl>
<dd>

**forInitialPlan:** `Optional<Boolean>` — Filter for plans valid as initial plans (not linked to billing, free, or auto-cancelling trial)
    
</dd>
</dl>

<dl>
<dd>

**forTrialExpiryPlan:** `Optional<Boolean>` — Filter for plans valid as trial expiry plans (not linked to billing or free)
    
</dd>
</dl>

<dl>
<dd>

**hasProductId:** `Optional<Boolean>` — Filter out plans that do not have a billing product ID
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**includeDraftVersions:** `Optional<Boolean>` — Include billing settings from draft versions for plans which have draft version
    
</dd>
</dl>

<dl>
<dd>

**planType:** `Optional<PlanType>` — Filter by plan type
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**scopedToCompanyId:** `Optional<String>` — Filter plans scoped to a specific company (custom plans)
    
</dd>
</dl>

<dl>
<dd>

**withEntitlements:** `Optional<Boolean>` — Include each plan's entitlements in the response
    
</dd>
</dl>

<dl>
<dd>

**withPublishedVersion:** `Optional<Boolean>` — Only return plans that have a published version
    
</dd>
</dl>

<dl>
<dd>

**withoutEntitlementForIncludeDrafts:** `Optional<Boolean>` — With without_entitlement_for, also treat an entitlement on a plan's draft version as existing
    
</dd>
</dl>

<dl>
<dd>

**withoutEntitlementFor:** `Optional<String>` — Filter out plans that already have a plan entitlement for the specified feature ID
    
</dd>
</dl>

<dl>
<dd>

**withoutPaidProductId:** `Optional<Boolean>` — Filter out plans that have a paid billing product ID
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.listPlanIssues() -> ListPlanIssuesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().listPlanIssues(
    ListPlanIssuesRequest
        .builder()
        .planId("plan_id")
        .planVersionId("plan_version_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.deletePlanVersion(planVersionId) -> DeletePlanVersionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().deletePlanVersion(
    "plan_version_id",
    DeletePlanVersionRequest
        .builder()
        .promoteArchivedVersion(true)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionId:** `String` — plan_version_id
    
</dd>
</dl>

<dl>
<dd>

**promoteArchivedVersion:** `Optional<Boolean>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.getPlanVersionDiff(planVersionId) -> GetPlanVersionDiffResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().getPlanVersionDiff(
    "plan_version_id",
    GetPlanVersionDiffRequest
        .builder()
        .against("against")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionId:** `String` — plan_version_id
    
</dd>
</dl>

<dl>
<dd>

**against:** `Optional<String>` — The version to compare against. Defaults to the plan's published version.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.previewNativePublish(planVersionId, request) -> PreviewNativePublishResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().previewNativePublish(
    "plan_version_id",
    PublishPlanVersionRequestBody
        .builder()
        .migrationStrategy(PlanVersionMigrationStrategy.END_OF_BILLING_PERIOD)
        .excludedCompanyIds(
            Arrays.asList("excluded_company_ids")
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionId:** `String` — plan_version_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `PublishPlanVersionRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.publishPlanVersion(planVersionId, request) -> PublishPlanVersionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().publishPlanVersion(
    "plan_version_id",
    PublishPlanVersionRequestBody
        .builder()
        .migrationStrategy(PlanVersionMigrationStrategy.END_OF_BILLING_PERIOD)
        .excludedCompanyIds(
            Arrays.asList("excluded_company_ids")
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionId:** `String` — plan_version_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `PublishPlanVersionRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plans.previewPublishPlanVersion(planVersionId, request) -> PreviewPublishPlanVersionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plans().previewPublishPlanVersion(
    "plan_version_id",
    PublishPlanVersionRequestBody
        .builder()
        .migrationStrategy(PlanVersionMigrationStrategy.END_OF_BILLING_PERIOD)
        .excludedCompanyIds(
            Arrays.asList("excluded_company_ids")
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionId:** `String` — plan_version_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `PublishPlanVersionRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## components
<details><summary><code>client.components.listComponents() -> ListComponentsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().listComponents(
    ListComponentsRequest
        .builder()
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.components.createComponent(request) -> CreateComponentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().createComponent(
    CreateComponentRequestBody
        .builder()
        .entityType(ComponentEntityType.BILLING)
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ast:** `Optional<Map<String, Double>>` 
    
</dd>
</dl>

<dl>
<dd>

**entityType:** `ComponentEntityType` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.components.getComponent(componentId) -> GetComponentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().getComponent("component_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**componentId:** `String` — component_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.components.updateComponent(componentId, request) -> UpdateComponentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().updateComponent(
    "component_id",
    UpdateComponentRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**componentId:** `String` — component_id
    
</dd>
</dl>

<dl>
<dd>

**ast:** `Optional<Map<String, Double>>` 
    
</dd>
</dl>

<dl>
<dd>

**entityType:** `Optional<ComponentEntityType>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**state:** `Optional<ComponentState>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.components.deleteComponent(componentId) -> DeleteComponentResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().deleteComponent("component_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**componentId:** `String` — component_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.components.bindCatalog(componentId, request) -> BindCatalogResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().bindCatalog(
    "component_id",
    BindCatalogRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**componentId:** `String` — component_id
    
</dd>
</dl>

<dl>
<dd>

**catalogId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.components.countComponents() -> CountComponentsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().countComponents(
    CountComponentsRequest
        .builder()
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.components.previewComponentData() -> PreviewComponentDataResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.components().previewComponentData(
    PreviewComponentDataRequest
        .builder()
        .companyId("company_id")
        .componentId("component_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**componentId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## planbundle
<details><summary><code>client.planbundle.createCustomPlanBundle(request) -> CreateCustomPlanBundleResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planbundle().createCustomPlanBundle(
    CreateCustomPlanBundleRequestBody
        .builder()
        .billingProduct(
            UpsertBillingProductRequestBody
                .builder()
                .chargeType(ChargeType.FREE)
                .isTrialable(true)
                .build()
        )
        .plan(
            CreateCustomPlanBundlePlanRequestBody
                .builder()
                .companyId("company_id")
                .name("name")
                .build()
        )
        .entitlements(
            Arrays.asList(
                PlanBundleEntitlementRequestBody
                    .builder()
                    .action(PlanBundleAction.CREATE)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProduct:** `UpsertBillingProductRequestBody` 
    
</dd>
</dl>

<dl>
<dd>

**creditGrants:** `Optional<List<PlanBundleCreditGrantRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**entitlements:** `List<PlanBundleEntitlementRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**plan:** `CreateCustomPlanBundlePlanRequestBody` 
    
</dd>
</dl>

<dl>
<dd>

**renewalDestination:** `Optional<RenewalDestinationRequestBody>` — Where the company moves at term end when renewal_policy is migrate_to_plan. Required for that policy and refused for any other.
    
</dd>
</dl>

<dl>
<dd>

**renewalPolicy:** `Optional<RenewalPolicy>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planbundle.createPlanBundle(request) -> CreatePlanBundleResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planbundle().createPlanBundle(
    CreatePlanBundleRequestBody
        .builder()
        .plan(
            CreatePlanRequestBody
                .builder()
                .name("name")
                .planType(PlanType.PLAN)
                .build()
        )
        .entitlements(
            Arrays.asList(
                PlanBundleEntitlementRequestBody
                    .builder()
                    .action(PlanBundleAction.CREATE)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProduct:** `Optional<UpsertBillingProductRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**creditGrants:** `Optional<List<PlanBundleCreditGrantRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**entitlements:** `List<PlanBundleEntitlementRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**plan:** `CreatePlanRequestBody` 
    
</dd>
</dl>

<dl>
<dd>

**renewalPolicy:** `Optional<RenewalPolicy>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planbundle.updatePlanBundle(planId, request) -> UpdatePlanBundleResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planbundle().updatePlanBundle(
    "plan_id",
    UpdatePlanBundleRequestBody
        .builder()
        .plan(
            UpdatePlanRequestBody
                .builder()
                .name("name")
                .build()
        )
        .entitlements(
            Arrays.asList(
                PlanBundleEntitlementRequestBody
                    .builder()
                    .action(PlanBundleAction.CREATE)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>

<dl>
<dd>

**billingProduct:** `Optional<UpsertBillingProductRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**creditGrants:** `Optional<List<PlanBundleCreditGrantRequestBody>>` 
    
</dd>
</dl>

<dl>
<dd>

**entitlements:** `List<PlanBundleEntitlementRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**plan:** `UpdatePlanRequestBody` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**renewalDestination:** `Optional<RenewalDestinationRequestBody>` — Where the company moves at term end when the version's renewal_policy is migrate_to_plan. Left out, the version keeps the destination it has; refused for any other policy.
    
</dd>
</dl>

<dl>
<dd>

**renewalPolicy:** `Optional<RenewalPolicy>` 
    
</dd>
</dl>

<dl>
<dd>

**term:** `Optional<PlanVersionTerm>` — Which term of a custom plan the edit changes when no plan_version_id names it: current_term, the default, or next_term, which drafts from the staged next term. Refused when the plan's open draft is for the other term.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## customplangrouprollouts
<details><summary><code>client.customplangrouprollouts.listGroupRollouts() -> ListGroupRolloutsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.customplangrouprollouts().listGroupRollouts(
    ListGroupRolloutsRequest
        .builder()
        .planId("plan_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.customplangrouprollouts.getGroupRollout(customPlanGroupRolloutId) -> GetGroupRolloutResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.customplangrouprollouts().getGroupRollout("custom_plan_group_rollout_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**customPlanGroupRolloutId:** `String` — custom_plan_group_rollout_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.customplangrouprollouts.copyCustomPlan(planId, request) -> CopyCustomPlanResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.customplangrouprollouts().copyCustomPlan(
    "plan_id",
    CopyCustomPlanRequestBody
        .builder()
        .companyId("company_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>

<dl>
<dd>

**companyId:** `String` — The company the copy is for, such as a location the plan's company pays for.
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` — The copy's name. Defaults to the source plan's.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.customplangrouprollouts.previewGroupRollout(planId) -> PreviewGroupRolloutResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.customplangrouprollouts().previewGroupRollout(
    "plan_id",
    PreviewGroupRolloutRequest
        .builder()
        .fromPlanVersionId("from_plan_version_id")
        .toPlanVersionId("to_plan_version_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>

<dl>
<dd>

**fromPlanVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**toPlanVersionId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.customplangrouprollouts.startGroupRollout(planId, request) -> StartGroupRolloutResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.customplangrouprollouts().startGroupRollout(
    "plan_id",
    StartGroupRolloutRequestBody
        .builder()
        .excludedCompanyIds(
            Arrays.asList("excluded_company_ids")
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planId:** `String` — plan_id
    
</dd>
</dl>

<dl>
<dd>

**excludedCompanyIds:** `List<String>` — Companies the payer pays for whose custom plans keep their current version.
    
</dd>
</dl>

<dl>
<dd>

**fromPlanVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**toPlanVersionId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## dataexports
<details><summary><code>client.dataexports.listDataExports() -> ListDataExportsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.dataexports().listDataExports(
    ListDataExportsRequest
        .builder()
        .exportType(DataExportType.AUDIT_LOG)
        .status(DataExportStatus.FAILURE)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**exportType:** `Optional<DataExportType>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<DataExportStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.dataexports.createDataExport(request) -> CreateDataExportResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.dataexports().createDataExport(
    CreateDataExportRequestBody
        .builder()
        .exportType(DataExportType.AUDIT_LOG)
        .outputFileType(DataExportOutputFileType.CSV)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**exportType:** `DataExportType` 
    
</dd>
</dl>

<dl>
<dd>

**metadata:** `Optional<DataExportMetadata>` 
    
</dd>
</dl>

<dl>
<dd>

**notificationEmailRecipientEmailAddresses:** `Optional<List<String>>` — Account member emails to notify when the export completes; empty means the artifact is only retrievable via the API
    
</dd>
</dl>

<dl>
<dd>

**outputFileType:** `DataExportOutputFileType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.dataexports.getDataExport(dataExportId) -> GetDataExportResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.dataexports().getDataExport("data_export_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**dataExportId:** `String` — data_export_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.dataexports.getDataExportArtifact(dataExportId) -> InputStream</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.dataexports().getDataExportArtifact("data_export_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**dataExportId:** `String` — data_export_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## events
<details><summary><code>client.events.createEventBatch(request) -> CreateEventBatchResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().createEventBatch(
    CreateEventBatchRequestBody
        .builder()
        .events(
            Arrays.asList(
                CreateEventRequestBody
                    .builder()
                    .eventType(EventType.FLAG_CHECK)
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**events:** `List<CreateEventRequestBody>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.getEventSummaries() -> GetEventSummariesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().getEventSummaries(
    GetEventSummariesRequest
        .builder()
        .eventSubtypes(
            Arrays.asList("event_subtypes")
        )
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**eventSubtypes:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.listEvents() -> ListEventsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().listEvents(
    ListEventsRequest
        .builder()
        .eventTypes(
            Arrays.asList(EventType.FLAG_CHECK)
        )
        .companyId("company_id")
        .eventSubtype("event_subtype")
        .flagId("flag_id")
        .idempotencyKey("idempotency_key")
        .userId("user_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**eventSubtype:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**eventTypes:** `Optional<EventType>` 
    
</dd>
</dl>

<dl>
<dd>

**flagId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**idempotencyKey:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**userId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.createEvent(request) -> CreateEventResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().createEvent(
    CreateEventRequestBody
        .builder()
        .eventType(EventType.FLAG_CHECK)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `CreateEventRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.getEvent(eventId) -> GetEventResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().getEvent("event_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**eventId:** `String` — event_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.getInferenceCost() -> GetInferenceCostResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().getInferenceCost(
    GetInferenceCostRequest
        .builder()
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**endTime:** `Optional<OffsetDateTime>` — End of the window (exclusive). Pass together with start_time; when both are omitted, the current calendar month in UTC is used
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `Optional<OffsetDateTime>` — Start of the window (inclusive). Pass together with end_time; when both are omitted, the current calendar month in UTC is used
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.listInferenceCostRates() -> ListInferenceCostRatesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().listInferenceCostRates(
    ListInferenceCostRatesRequest
        .builder()
        .provider("provider")
        .responseModel("response_model")
        .scope(InferenceCostRateScope.ACCOUNT)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**provider:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**responseModel:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**scope:** `Optional<InferenceCostRateScope>` — Only list rates from this sheet: list_price for Schematic's list prices, account for the environment's own rate sheet.
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.listAccountInferenceCostRates() -> ListAccountInferenceCostRatesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().listAccountInferenceCostRates(
    ListAccountInferenceCostRatesRequest
        .builder()
        .provider("provider")
        .responseModel("response_model")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**provider:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**responseModel:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.createAccountInferenceCostRate(request) -> CreateAccountInferenceCostRateResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().createAccountInferenceCostRate(
    CreateAccountInferenceCostRateRequestBody
        .builder()
        .provider("provider")
        .responseModel("response_model")
        .startingAt(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .rates(
            new HashMap<String, Double>() {{
                put("key", 1.1);
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**currency:** `Optional<String>` — Three-letter currency code the rates are in, matched against the event's currency. Defaults to usd.
    
</dd>
</dl>

<dl>
<dd>

**provider:** `String` — Provider the event reports, such as anthropic or openai. Matched case-insensitively.
    
</dd>
</dl>

<dl>
<dd>

**rates:** `Map<String, Double>` — Cost of a single token in the row's currency, keyed by input_tokens, cached_input_tokens, cache_creation_input_tokens and output_tokens. input_tokens prices only the input left after the cached and cache-creation subsets, and output_tokens includes reasoning.
    
</dd>
</dl>

<dl>
<dd>

**responseModel:** `String` — Model the response reports. A dated snapshot such as claude-sonnet-4-5-20250929 falls back to the undated name when the sheet has no row for the dated one.
    
</dd>
</dl>

<dl>
<dd>

**startingAt:** `OffsetDateTime` — When the rate takes effect. It applies to events captured from then until the next row for the same provider, model and currency.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.updateAccountInferenceCostRate(inferenceRateSheetId, request) -> UpdateAccountInferenceCostRateResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().updateAccountInferenceCostRate(
    "inference_rate_sheet_id",
    UpdateAccountInferenceCostRateRequestBody
        .builder()
        .rates(
            new HashMap<String, Double>() {{
                put("key", 1.1);
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**inferenceRateSheetId:** `String` — inference_rate_sheet_id
    
</dd>
</dl>

<dl>
<dd>

**rates:** `Map<String, Double>` — Cost of a single token in the row's currency, keyed by input_tokens, cached_input_tokens, cache_creation_input_tokens and output_tokens. input_tokens prices only the input left after the cached and cache-creation subsets, and output_tokens includes reasoning.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.deleteAccountInferenceCostRate(inferenceRateSheetId) -> DeleteAccountInferenceCostRateResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().deleteAccountInferenceCostRate("inference_rate_sheet_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**inferenceRateSheetId:** `String` — inference_rate_sheet_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.getOtlpEnvironmentSettings() -> GetOtlpEnvironmentSettingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().getOtlpEnvironmentSettings();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.upsertOtlpEnvironmentSettings(request) -> UpsertOtlpEnvironmentSettingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().upsertOtlpEnvironmentSettings(
    UpsertOtlpEnvironmentSettingsRequestBody
        .builder()
        .toolEventsEnabled(true)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyAttribute:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**companyKey:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**toolEventsEnabled:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**userAttribute:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**userKey:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.deleteOtlpEnvironmentSettings() -> DeleteOtlpEnvironmentSettingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().deleteOtlpEnvironmentSettings();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.events.getSegmentIntegrationStatus() -> GetSegmentIntegrationStatusResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.events().getSegmentIntegrationStatus();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## features
<details><summary><code>client.features.listFeatures() -> ListFeaturesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().listFeatures(
    ListFeaturesRequest
        .builder()
        .featureType(
            Arrays.asList(FeatureType.BOOLEAN)
        )
        .ids(
            Arrays.asList("ids")
        )
        .booleanRequireEvent(true)
        .managedBy(BillingProviderType.METRONOME)
        .planVersionId("plan_version_id")
        .q("q")
        .withoutCompanyOverrideFor("without_company_override_for")
        .withoutPlanEntitlementFor("without_plan_entitlement_for")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**booleanRequireEvent:** `Optional<Boolean>` — Only return boolean features if there is an associated event. Automatically includes boolean in the feature types filter.
    
</dd>
</dl>

<dl>
<dd>

**featureType:** `Optional<FeatureType>` — Filter by one or more feature types (boolean, event, trait)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**managedBy:** `Optional<BillingProviderType>` — Filter for features managed by a billing provider, or by Schematic (no billing provider)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter by plan version ID when used with without_plan_entitlement_for; if not provided, the latest published version is used
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by feature name or ID
    
</dd>
</dl>

<dl>
<dd>

**withoutCompanyOverrideFor:** `Optional<String>` — Filter out features that have an unexpired company override for the specified company ID
    
</dd>
</dl>

<dl>
<dd>

**withoutPlanEntitlementFor:** `Optional<String>` — Filter out features that already have a plan entitlement for the specified plan ID
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.createFeature(request) -> CreateFeatureResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().createFeature(
    CreateFeatureRequestBody
        .builder()
        .description("description")
        .featureType(FeatureType.BOOLEAN)
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**description:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**eventSource:** `Optional<FeatureEventSource>` — Which event stream meters this feature; defaults to track, and cannot change after creation. Inference is only valid on event features: their event_subtype matches the event label on inference events, and they meter through credits only.
    
</dd>
</dl>

<dl>
<dd>

**eventSubtype:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**featureType:** `FeatureType` 
    
</dd>
</dl>

<dl>
<dd>

**flag:** `Optional<CreateOrUpdateFlagRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**icon:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**lifecyclePhase:** `Optional<FeatureLifecyclePhase>` 
    
</dd>
</dl>

<dl>
<dd>

**maintainerAccountMemberId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**pluralName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**singularName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.getFeature(featureId) -> GetFeatureResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().getFeature("feature_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `String` — feature_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.updateFeature(featureId, request) -> UpdateFeatureResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().updateFeature(
    "feature_id",
    UpdateFeatureRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `String` — feature_id
    
</dd>
</dl>

<dl>
<dd>

**description:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**eventSource:** `Optional<FeatureEventSource>` — Which event stream meters this feature. It is fixed at creation: an update that changes it is rejected.
    
</dd>
</dl>

<dl>
<dd>

**eventSubtype:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**featureType:** `Optional<FeatureType>` 
    
</dd>
</dl>

<dl>
<dd>

**flag:** `Optional<CreateOrUpdateFlagRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**icon:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**lifecyclePhase:** `Optional<FeatureLifecyclePhase>` 
    
</dd>
</dl>

<dl>
<dd>

**maintainerAccountMemberId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**pluralName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**singularName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.deleteFeature(featureId) -> DeleteFeatureResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().deleteFeature("feature_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `String` — feature_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.upsertFeatureForBillingProduct(request) -> UpsertFeatureForBillingProductResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().upsertFeatureForBillingProduct(
    CreateBillingLinkedFeatureRequestBody
        .builder()
        .billingProvider(BillingProviderType.METRONOME)
        .description("description")
        .externalResourceId("external_resource_id")
        .featureType(FeatureType.BOOLEAN)
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingProvider:** `BillingProviderType` 
    
</dd>
</dl>

<dl>
<dd>

**description:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**eventSource:** `Optional<FeatureEventSource>` — Which event stream meters this feature; defaults to track, and cannot change after creation. Inference is only valid on event features: their event_subtype matches the event label on inference events, and they meter through credits only.
    
</dd>
</dl>

<dl>
<dd>

**eventSubtype:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**externalResourceId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**featureType:** `FeatureType` 
    
</dd>
</dl>

<dl>
<dd>

**flag:** `Optional<CreateOrUpdateFlagRequestBody>` 
    
</dd>
</dl>

<dl>
<dd>

**icon:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**lifecyclePhase:** `Optional<FeatureLifecyclePhase>` 
    
</dd>
</dl>

<dl>
<dd>

**maintainerAccountMemberId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**pluralName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**singularName:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**traitId:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.countFeatures() -> CountFeaturesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().countFeatures(
    CountFeaturesRequest
        .builder()
        .featureType(
            Arrays.asList(FeatureType.BOOLEAN)
        )
        .ids(
            Arrays.asList("ids")
        )
        .booleanRequireEvent(true)
        .managedBy(BillingProviderType.METRONOME)
        .planVersionId("plan_version_id")
        .q("q")
        .withoutCompanyOverrideFor("without_company_override_for")
        .withoutPlanEntitlementFor("without_plan_entitlement_for")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**booleanRequireEvent:** `Optional<Boolean>` — Only return boolean features if there is an associated event. Automatically includes boolean in the feature types filter.
    
</dd>
</dl>

<dl>
<dd>

**featureType:** `Optional<FeatureType>` — Filter by one or more feature types (boolean, event, trait)
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**managedBy:** `Optional<BillingProviderType>` — Filter for features managed by a billing provider, or by Schematic (no billing provider)
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` — Filter by plan version ID when used with without_plan_entitlement_for; if not provided, the latest published version is used
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by feature name or ID
    
</dd>
</dl>

<dl>
<dd>

**withoutCompanyOverrideFor:** `Optional<String>` — Filter out features that have an unexpired company override for the specified company ID
    
</dd>
</dl>

<dl>
<dd>

**withoutPlanEntitlementFor:** `Optional<String>` — Filter out features that already have a plan entitlement for the specified plan ID
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.listFlags() -> ListFlagsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().listFlags(
    ListFlagsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .featureId("feature_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by flag name, key, or ID
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.createFlag(request) -> CreateFlagResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().createFlag(
    CreateFlagRequestBody
        .builder()
        .description("description")
        .flagType("boolean")
        .key("key")
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `CreateFlagRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.getFlag(flagId) -> GetFlagResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().getFlag("flag_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**flagId:** `String` — flag_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.updateFlag(flagId, request) -> UpdateFlagResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().updateFlag(
    "flag_id",
    CreateFlagRequestBody
        .builder()
        .description("description")
        .flagType("boolean")
        .key("key")
        .name("name")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**flagId:** `String` — flag_id
    
</dd>
</dl>

<dl>
<dd>

**request:** `CreateFlagRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.deleteFlag(flagId) -> DeleteFlagResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().deleteFlag("flag_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**flagId:** `String` — flag_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.updateFlagRules(flagId, request) -> UpdateFlagRulesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().updateFlagRules(
    "flag_id",
    UpdateFlagRulesRequestBody
        .builder()
        .rules(
            Arrays.asList(
                CreateOrUpdateRuleRequestBody
                    .builder()
                    .name("name")
                    .priority(1000000L)
                    .value(true)
                    .conditionGroups(
                        Arrays.asList(
                            CreateOrUpdateConditionGroupRequestBody
                                .builder()
                                .conditions(
                                    Arrays.asList(
                                        CreateOrUpdateConditionRequestBody
                                            .builder()
                                            .conditionType(ConditionType.BASE_PLAN)
                                            .operator(ComparableOperator.EQ)
                                            .resourceIds(
                                                Arrays.asList("resource_ids")
                                            )
                                            .build()
                                    )
                                )
                                .build()
                        )
                    )
                    .conditions(
                        Arrays.asList(
                            CreateOrUpdateConditionRequestBody
                                .builder()
                                .conditionType(ConditionType.BASE_PLAN)
                                .operator(ComparableOperator.EQ)
                                .resourceIds(
                                    Arrays.asList("resource_ids")
                                )
                                .build()
                        )
                    )
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**flagId:** `String` — flag_id
    
</dd>
</dl>

<dl>
<dd>

**rules:** `List<CreateOrUpdateRuleRequestBody>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.checkFlag(key, request) -> CheckFlagResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().checkFlag(
    "key",
    CheckFlagRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**key:** `String` — key
    
</dd>
</dl>

<dl>
<dd>

**request:** `CheckFlagRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.checkAndReserveFlag(key, request) -> CheckAndReserveFlagResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().checkAndReserveFlag(
    "key",
    CheckAndReserveFlagRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**key:** `String` — key
    
</dd>
</dl>

<dl>
<dd>

**company:** `Optional<Map<String, String>>` 
    
</dd>
</dl>

<dl>
<dd>

**expiresAt:** `Optional<OffsetDateTime>` — When the hold lapses if no track or inference event settles it; defaults to one minute from now and may be at most 24 hours out. The unspent hold is refunded on expiry
    
</dd>
</dl>

<dl>
<dd>

**idempotencyKey:** `Optional<String>` — A caller-chosen key for safe retries: a second request with the same key returns the original reservation instead of taking another hold
    
</dd>
</dl>

<dl>
<dd>

**preflight:** `Optional<PreflightRequestBody>` — Hypothetical usage to evaluate the flag against. When credit_cost names the entitlement's credit, that cost is what gets held; otherwise, when event_quantities names the entitlement's event subtype, the hold is that event priced at the entitlement's consumption rate and quantity rates, and quantity is ignored; otherwise the hold is the entitlement's consumption rate times quantity, or, when quantity is omitted, times the usage stated here
    
</dd>
</dl>

<dl>
<dd>

**quantity:** `Optional<Double>` — Units of the feature the operation will consume. Sets the hold size together with the entitlement's consumption rate, and is echoed back on the reservation for the settling track event. When it is omitted the units come from preflight.event_usage.quantity, if that event subtype is the entitlement's, else from preflight.usage, else 1. Ignored when preflight.event_quantities names the entitlement's event subtype, whose quantity is used instead
    
</dd>
</dl>

<dl>
<dd>

**user:** `Optional<Map<String, String>>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.checkFlags(request) -> CheckFlagsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().checkFlags(
    CheckFlagRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `CheckFlagRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.checkFlagsBulk(request) -> CheckFlagsBulkResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().checkFlagsBulk(
    CheckFlagsBulkRequestBody
        .builder()
        .contexts(
            Arrays.asList(
                CheckFlagRequestBody
                    .builder()
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**contexts:** `List<CheckFlagRequestBody>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.features.countFlags() -> CountFlagsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.features().countFlags(
    CountFlagsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .featureId("feature_id")
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` — Search by flag name, key, or ID
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## insights
<details><summary><code>client.insights.getActivity() -> GetActivityResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.insights().getActivity(
    GetActivityRequest
        .builder()
        .limit(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**limit:** `Optional<Long>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.insights.getEnvironmentFeatureUsageTimeSeries() -> GetEnvironmentFeatureUsageTimeSeriesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.insights().getEnvironmentFeatureUsageTimeSeries(
    GetEnvironmentFeatureUsageTimeSeriesRequest
        .builder()
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .featureId("feature_id")
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .granularity(TimeSeriesGranularity.DAILY)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**endTime:** `OffsetDateTime` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**granularity:** `Optional<TimeSeriesGranularity>` 
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `OffsetDateTime` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.insights.getPlanGrowth() -> GetPlanGrowthResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.insights().getPlanGrowth(
    GetPlanGrowthRequest
        .builder()
        .months(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**months:** `Optional<Long>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.insights.getSummary() -> GetSummaryResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.insights().getSummary();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.insights.getTopFeaturesByUsage() -> GetTopFeaturesByUsageResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.insights().getTopFeaturesByUsage(
    GetTopFeaturesByUsageRequest
        .builder()
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .limit(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**endTime:** `OffsetDateTime` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `OffsetDateTime` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.insights.getEnvironmentTraitUsageTimeSeries() -> GetEnvironmentTraitUsageTimeSeriesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.insights().getEnvironmentTraitUsageTimeSeries(
    GetEnvironmentTraitUsageTimeSeriesRequest
        .builder()
        .endTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .featureId("feature_id")
        .startTime(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .granularity(TimeSeriesGranularity.DAILY)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**endTime:** `OffsetDateTime` 
    
</dd>
</dl>

<dl>
<dd>

**featureId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**granularity:** `Optional<TimeSeriesGranularity>` 
    
</dd>
</dl>

<dl>
<dd>

**startTime:** `OffsetDateTime` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## integrationsapi
<details><summary><code>client.integrationsapi.runIntegration(integrationId) -> RunIntegrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().runIntegration("integration_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**integrationId:** `String` — integration_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.runIntegrationPartial(integrationId, request) -> RunIntegrationPartialResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().runIntegrationPartial(
    "integration_id",
    RunIntegrationPartialRequestBody
        .builder()
        .resourceTypes(
            Arrays.asList("resource_types")
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**integrationId:** `String` — integration_id
    
</dd>
</dl>

<dl>
<dd>

**resourceTypes:** `List<String>` — The resource types to import, such as products, customers or subscriptions.
    
</dd>
</dl>

<dl>
<dd>

**since:** `Optional<OffsetDateTime>` — Import only records updated on or after this time. Zuora applies it to accounts and subscriptions; other integrations and catalogs ignore it. When omitted, everything is imported.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.listIntegrations() -> ListIntegrationsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().listIntegrations(
    ListIntegrationsRequest
        .builder()
        .excludeIds(
            Arrays.asList("exclude_ids")
        )
        .billingOnly(true)
        .id("id")
        .state(IntegrationState.ACTIVE)
        .type(IntegrationType.CLERK)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**billingOnly:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**excludeIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**id:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**state:** `Optional<IntegrationState>` 
    
</dd>
</dl>

<dl>
<dd>

**type:** `Optional<IntegrationType>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.getIntegrationWebhookUrl(type) -> GetIntegrationWebhookUrlResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().getIntegrationWebhookUrl("type");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**type:** `String` — type
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.installIntegration(request) -> InstallIntegrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().installIntegration(
    InstallIntegrationRequestBody
        .builder()
        .type(IntegrationType.CLERK)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `InstallIntegrationRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.startDataImport(request) -> StartDataImportResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().startDataImport(
    StartDataImportRequestBody
        .builder()
        .integrationId("integration_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyMatchingCriteria:** `Optional<CompanyMatchingCriteria>` 
    
</dd>
</dl>

<dl>
<dd>

**companyMatchingField:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**integrationId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.loadSampleDataSet() -> LoadSampleDataSetResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().loadSampleDataSet();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.setStripePaymentsOnly(request) -> SetStripePaymentsOnlyResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().setStripePaymentsOnly(
    SetStripePaymentsOnlyRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**paymentsOnly:** `Optional<Boolean>` — True to have Stripe only collect payments on the invoices Schematic issues. False to have Stripe bill as well.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.getStripeSandboxClaimLink() -> GetStripeSandboxClaimLinkResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().getStripeSandboxClaimLink();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.getStripeSandboxKeys() -> GetStripeSandboxKeysResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().getStripeSandboxKeys();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.claimStripeSandboxKeys(request) -> ClaimStripeSandboxKeysResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().claimStripeSandboxKeys(
    ClaimStripeSandboxKeysRequestBody
        .builder()
        .token("token")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**token:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.assumeStripeInstalled(request) -> AssumeStripeInstalledResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().assumeStripeInstalled(
    InstallIntegrationRequestBody
        .builder()
        .type(IntegrationType.CLERK)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `InstallIntegrationRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.installStripe(request) -> InstallStripeResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().installStripe(
    InstallIntegrationRequestBody
        .builder()
        .type(IntegrationType.CLERK)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**request:** `InstallIntegrationRequestBody` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.installStripeClaimableSandbox(request) -> InstallStripeClaimableSandboxResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().installStripeClaimableSandbox(
    InstallStripeSandboxRequestBody
        .builder()
        .email("email")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**country:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**email:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**seedSampleData:** `Optional<Boolean>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.listStripeSandboxCountries() -> ListStripeSandboxCountriesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().listStripeSandboxCountries();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.uninstallIntegration(integrationId) -> UninstallIntegrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().uninstallIntegration("integration_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**integrationId:** `String` — integration_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.getZuoraCalloutSigningSecret() -> GetZuoraCalloutSigningSecretResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().getZuoraCalloutSigningSecret();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.deleteZuoraCallout(event) -> DeleteZuoraCalloutResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().deleteZuoraCallout("event");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**event:** `String` — event
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.retryZuoraCalloutSetup(request) -> RetryZuoraCalloutSetupResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().retryZuoraCalloutSetup(
    RetryZuoraCalloutSetupRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**event:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.listZuoraCreditBundleMappings() -> ListZuoraCreditBundleMappingsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().listZuoraCreditBundleMappings(
    ListZuoraCreditBundleMappingsRequest
        .builder()
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.upsertZuoraCreditBundleMapping(request) -> UpsertZuoraCreditBundleMappingResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().upsertZuoraCreditBundleMapping(
    UpsertZuoraCreditBundleMappingRequestBody
        .builder()
        .creditBundleId("credit_bundle_id")
        .ratePlanId("rate_plan_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditBundleId:** `String` — The credit bundle a payment for the rate plan grants
    
</dd>
</dl>

<dl>
<dd>

**ratePlanId:** `String` — ID of the Zuora product rate plan the credit bundle is sold as
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.deleteZuoraCreditBundleMapping(mappingId) -> DeleteZuoraCreditBundleMappingResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().deleteZuoraCreditBundleMapping("mapping_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**mappingId:** `String` — mapping_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.getZuoraConnectionHealth() -> GetZuoraConnectionHealthResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().getZuoraConnectionHealth();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.integrationsapi.getZuoraNotifications() -> GetZuoraNotificationsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.integrationsapi().getZuoraNotifications();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## licenses
<details><summary><code>client.licenses.listLicenses() -> ListLicensesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.licenses().listLicenses(
    ListLicensesRequest
        .builder()
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .name("name")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.licenses.getSingleLicense(licenseId) -> GetSingleLicenseResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.licenses().getSingleLicense("license_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**licenseId:** `String` — license_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.licenses.countLicenses() -> CountLicensesResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.licenses().countLicenses(
    CountLicensesRequest
        .builder()
        .featureIds(
            Arrays.asList("feature_ids")
        )
        .ids(
            Arrays.asList("ids")
        )
        .name("name")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureIds:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## plangroups
<details><summary><code>client.plangroups.getPlanGroup() -> GetPlanGroupResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plangroups().getPlanGroup(
    GetPlanGroupRequest
        .builder()
        .includeCompanyCounts(true)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**includeCompanyCounts:** `Optional<Boolean>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plangroups.createPlanGroup(request) -> CreatePlanGroupResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plangroups().createPlanGroup(
    CreatePlanGroupRequestBody
        .builder()
        .checkoutCollectAddress(true)
        .checkoutCollectEmail(true)
        .checkoutCollectPhone(true)
        .checkoutCollectTaxId(true)
        .enableTaxCollection(true)
        .optInEnabled(true)
        .preventDowngradesWhenOverLimit(true)
        .preventSelfServiceDowngrade(true)
        .prorationBehavior(ProrationBehavior.CREATE_PRORATIONS)
        .showAsMonthlyPrices(true)
        .showCredits(true)
        .showEstimatedTotal(true)
        .showFeatureDescription(true)
        .showHardLimit(true)
        .showPeriodToggle(true)
        .showZeroPriceAsFree(true)
        .syncCustomerBillingDetails(true)
        .addOnIds(
            Arrays.asList("add_on_ids")
        )
        .orderedAddOns(
            Arrays.asList(
                OrderedPlansInGroup
                    .builder()
                    .planId("plan_id")
                    .build()
            )
        )
        .orderedBundleList(
            Arrays.asList(
                PlanGroupBundleOrder
                    .builder()
                    .bundleId("bundleId")
                    .build()
            )
        )
        .orderedPlans(
            Arrays.asList(
                OrderedPlansInGroup
                    .builder()
                    .planId("plan_id")
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**addOnCompatibilities:** `Optional<List<CompatiblePlans>>` 
    
</dd>
</dl>

<dl>
<dd>

**addOnIds:** `List<String>` — Use OrderedAddOns instead
    
</dd>
</dl>

<dl>
<dd>

**checkoutBundlePurchaseBehavior:** `Optional<CheckoutBundlePurchaseBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectAddress:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectEmail:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectPhone:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectTaxId:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**customCheckoutFields:** `Optional<List<CheckoutFieldInput>>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlanConfig:** `Optional<CustomPlanConfig>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**enableTaxCollection:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**fallbackPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**initialPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**initialPlanPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**optInEnabled:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**optInText:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**optInTitle:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedAddOns:** `List<OrderedPlansInGroup>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedBundleList:** `List<PlanGroupBundleOrder>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedPlans:** `List<OrderedPlansInGroup>` 
    
</dd>
</dl>

<dl>
<dd>

**preventDowngradesWhenOverLimit:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**preventSelfServiceDowngrade:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**preventSelfServiceDowngradeButtonText:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**preventSelfServiceDowngradeUrl:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**prorationBehavior:** `ProrationBehavior` 
    
</dd>
</dl>

<dl>
<dd>

**scheduledDowngradeBehavior:** `Optional<ScheduledDowngradeConfigBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**scheduledDowngradePreventWhenOverLimit:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**showAsMonthlyPrices:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showCredits:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showEstimatedTotal:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showFeatureDescription:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showHardLimit:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showPeriodToggle:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showZeroPriceAsFree:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**syncCustomerBillingDetails:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**trialDays:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**trialEligibilityPerPlan:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**trialExpiryPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**trialExpiryPlanPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**trialPaymentMethodRequired:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**upgradeActivation:** `Optional<UpgradeActivation>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.plangroups.updatePlanGroup(planGroupId, request) -> UpdatePlanGroupResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.plangroups().updatePlanGroup(
    "plan_group_id",
    UpdatePlanGroupRequestBody
        .builder()
        .checkoutCollectAddress(true)
        .checkoutCollectEmail(true)
        .checkoutCollectPhone(true)
        .checkoutCollectTaxId(true)
        .enableTaxCollection(true)
        .optInEnabled(true)
        .preventDowngradesWhenOverLimit(true)
        .preventSelfServiceDowngrade(true)
        .prorationBehavior(ProrationBehavior.CREATE_PRORATIONS)
        .showAsMonthlyPrices(true)
        .showCredits(true)
        .showEstimatedTotal(true)
        .showFeatureDescription(true)
        .showHardLimit(true)
        .showPeriodToggle(true)
        .showZeroPriceAsFree(true)
        .syncCustomerBillingDetails(true)
        .addOnIds(
            Arrays.asList("add_on_ids")
        )
        .orderedAddOns(
            Arrays.asList(
                OrderedPlansInGroup
                    .builder()
                    .planId("plan_id")
                    .build()
            )
        )
        .orderedBundleList(
            Arrays.asList(
                PlanGroupBundleOrder
                    .builder()
                    .bundleId("bundleId")
                    .build()
            )
        )
        .orderedPlans(
            Arrays.asList(
                OrderedPlansInGroup
                    .builder()
                    .planId("plan_id")
                    .build()
            )
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planGroupId:** `String` — plan_group_id
    
</dd>
</dl>

<dl>
<dd>

**addOnCompatibilities:** `Optional<List<CompatiblePlans>>` 
    
</dd>
</dl>

<dl>
<dd>

**addOnIds:** `List<String>` — Use OrderedAddOns instead
    
</dd>
</dl>

<dl>
<dd>

**checkoutBundlePurchaseBehavior:** `Optional<CheckoutBundlePurchaseBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectAddress:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectEmail:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectPhone:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**checkoutCollectTaxId:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**customCheckoutFields:** `Optional<List<CheckoutFieldInput>>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlanConfig:** `Optional<CustomPlanConfig>` 
    
</dd>
</dl>

<dl>
<dd>

**customPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**enableTaxCollection:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**fallbackPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**initialPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**initialPlanPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**optInEnabled:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**optInText:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**optInTitle:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedAddOns:** `List<OrderedPlansInGroup>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedBundleList:** `List<PlanGroupBundleOrder>` 
    
</dd>
</dl>

<dl>
<dd>

**orderedPlans:** `List<OrderedPlansInGroup>` 
    
</dd>
</dl>

<dl>
<dd>

**preventDowngradesWhenOverLimit:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**preventSelfServiceDowngrade:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**preventSelfServiceDowngradeButtonText:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**preventSelfServiceDowngradeUrl:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**prorationBehavior:** `ProrationBehavior` 
    
</dd>
</dl>

<dl>
<dd>

**scheduledDowngradeBehavior:** `Optional<ScheduledDowngradeConfigBehavior>` 
    
</dd>
</dl>

<dl>
<dd>

**scheduledDowngradePreventWhenOverLimit:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**showAsMonthlyPrices:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showCredits:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showEstimatedTotal:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showFeatureDescription:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showHardLimit:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showPeriodToggle:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**showZeroPriceAsFree:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**syncCustomerBillingDetails:** `Boolean` 
    
</dd>
</dl>

<dl>
<dd>

**trialDays:** `Optional<Long>` 
    
</dd>
</dl>

<dl>
<dd>

**trialEligibilityPerPlan:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**trialExpiryPlanId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**trialExpiryPlanPriceId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**trialPaymentMethodRequired:** `Optional<Boolean>` 
    
</dd>
</dl>

<dl>
<dd>

**upgradeActivation:** `Optional<UpgradeActivation>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## planmigrations
<details><summary><code>client.planmigrations.listCompanyMigrations() -> ListCompanyMigrationsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().listCompanyMigrations(
    ListCompanyMigrationsRequest
        .builder()
        .migrationId("migration_id")
        .q("q")
        .status(PlanVersionCompanyMigrationStatus.CANCELLED)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**migrationId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<PlanVersionCompanyMigrationStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.retryCompanyMigration(planVersionCompanyMigrationId) -> RetryCompanyMigrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().retryCompanyMigration("plan_version_company_migration_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionCompanyMigrationId:** `String` — plan_version_company_migration_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.countCompanyMigrations() -> CountCompanyMigrationsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().countCompanyMigrations(
    CountCompanyMigrationsRequest
        .builder()
        .migrationId("migration_id")
        .q("q")
        .status(PlanVersionCompanyMigrationStatus.CANCELLED)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**migrationId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<PlanVersionCompanyMigrationStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.listMigrations() -> ListMigrationsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().listMigrations(
    ListMigrationsRequest
        .builder()
        .featureId("feature_id")
        .featurePlanRolloutId("feature_plan_rollout_id")
        .planVersionId("plan_version_id")
        .status(PlanVersionMigrationStatus.CANCELLED)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**featurePlanRolloutId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<PlanVersionMigrationStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.createMigration(request) -> CreateMigrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().createMigration(
    CreateMigrationInput
        .builder()
        .planId("plan_id")
        .planVersionIdTo("plan_version_id_to")
        .strategy(PlanVersionMigrationStrategy.END_OF_BILLING_PERIOD)
        .targetPlanType(PlanType.PLAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyIds:** `Optional<List<String>>` 
    
</dd>
</dl>

<dl>
<dd>

**excludedCompanyIds:** `Optional<List<String>>` 
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionIdTo:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionIdsFrom:** `Optional<List<String>>` 
    
</dd>
</dl>

<dl>
<dd>

**prorationBehavior:** `Optional<MigrationProrationBehavior>` — How Stripe handles the price difference when companies are migrated. With strategy immediate, omitted means create_prorations. With end_of_billing_period only none is accepted and means the same as omitting it: the change lands on the renewal boundary, so there is nothing to prorate. With scheduled any value is accepted and omitted means none.
    
</dd>
</dl>

<dl>
<dd>

**scheduledAt:** `Optional<OffsetDateTime>` — When every company moves, for strategy scheduled. Must be in the future; the migration runs within about a minute of this time. Not accepted with other strategies.
    
</dd>
</dl>

<dl>
<dd>

**strategy:** `PlanVersionMigrationStrategy` 
    
</dd>
</dl>

<dl>
<dd>

**targetPlanType:** `PlanType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.getMigration(planVersionMigrationId) -> GetMigrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().getMigration("plan_version_migration_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionMigrationId:** `String` — plan_version_migration_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.cancelMigration(planVersionMigrationId) -> CancelMigrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().cancelMigration("plan_version_migration_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionMigrationId:** `String` — plan_version_migration_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.completeMigrationNow(planVersionMigrationId, request) -> CompleteMigrationNowResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().completeMigrationNow(
    "plan_version_migration_id",
    CompleteMigrationNowRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionMigrationId:** `String` — plan_version_migration_id
    
</dd>
</dl>

<dl>
<dd>

**prorationBehavior:** `Optional<MigrationProrationBehavior>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.reopenNextTerm(planVersionMigrationId) -> ReopenNextTermResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().reopenNextTerm("plan_version_migration_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionMigrationId:** `String` — plan_version_migration_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.retryMigration(planVersionMigrationId, request) -> RetryMigrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().retryMigration(
    "plan_version_migration_id",
    RetryMigrationRequestBody
        .builder()
        .errorCodes(
            Arrays.asList(MigrationErrorCode.AMBIGUOUS_SUBSCRIPTION_ITEM)
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionMigrationId:** `String` — plan_version_migration_id
    
</dd>
</dl>

<dl>
<dd>

**errorCodes:** `List<MigrationErrorCode>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.retryNextTerm(planVersionMigrationId) -> RetryNextTermResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().retryNextTerm("plan_version_migration_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**planVersionMigrationId:** `String` — plan_version_migration_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.countMigrations() -> CountMigrationsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().countMigrations(
    CountMigrationsRequest
        .builder()
        .featureId("feature_id")
        .featurePlanRolloutId("feature_plan_rollout_id")
        .planVersionId("plan_version_id")
        .status(PlanVersionMigrationStatus.CANCELLED)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**featureId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**featurePlanRolloutId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<PlanVersionMigrationStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.planmigrations.previewMigration(request) -> PreviewMigrationResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.planmigrations().previewMigration(
    PreviewMigrationRequestBody
        .builder()
        .planId("plan_id")
        .planVersionIdTo("plan_version_id_to")
        .targetPlanType(PlanType.PLAN)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyIds:** `Optional<List<String>>` 
    
</dd>
</dl>

<dl>
<dd>

**planId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionIdTo:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**planVersionIdsFrom:** `Optional<List<String>>` 
    
</dd>
</dl>

<dl>
<dd>

**targetPlanType:** `PlanType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## componentspublic
<details><summary><code>client.componentspublic.getPublicPlans() -> GetPublicPlansResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.componentspublic().getPublicPlans();
```
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## scheduledcheckout
<details><summary><code>client.scheduledcheckout.listScheduledCheckouts() -> ListScheduledCheckoutsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.scheduledcheckout().listScheduledCheckouts(
    ListScheduledCheckoutsRequest
        .builder()
        .companyId("company_id")
        .status(ScheduledCheckoutStatus.CANCELLED)
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<ScheduledCheckoutStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.scheduledcheckout.createScheduledCheckout(request) -> CreateScheduledCheckoutResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.scheduledcheckout().createScheduledCheckout(
    CreateScheduledCheckoutRequest
        .builder()
        .companyId("company_id")
        .executeAfter(OffsetDateTime.parse("2024-01-15T09:30:00Z"))
        .fromPlanId("from_plan_id")
        .toPlanId("to_plan_id")
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**companyId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**executeAfter:** `OffsetDateTime` 
    
</dd>
</dl>

<dl>
<dd>

**fromPlanId:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**toPlanId:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.scheduledcheckout.getScheduledCheckout(scheduledCheckoutId) -> GetScheduledCheckoutResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.scheduledcheckout().getScheduledCheckout("scheduled_checkout_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**scheduledCheckoutId:** `String` — scheduled_checkout_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.scheduledcheckout.updateScheduledCheckout(scheduledCheckoutId, request) -> UpdateScheduledCheckoutResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.scheduledcheckout().updateScheduledCheckout(
    "scheduled_checkout_id",
    UpdateScheduledCheckoutRequest
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**scheduledCheckoutId:** `String` — scheduled_checkout_id
    
</dd>
</dl>

<dl>
<dd>

**executeAfter:** `Optional<OffsetDateTime>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<ScheduledCheckoutStatus>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## accesstokens
<details><summary><code>client.accesstokens.issueTemporaryAccessToken(request) -> IssueTemporaryAccessTokenResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.accesstokens().issueTemporaryAccessToken(
    IssueTemporaryAccessTokenRequestBody
        .builder()
        .resourceType("company")
        .lookup(
            new HashMap<String, String>() {{
                put("key", "value");
            }}
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**lookup:** `Map<String, String>` — Key-value pairs that identify the company the token is for, such as {"id": "your-company-id"}.
    
</dd>
</dl>

<dl>
<dd>

**resourceType:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**scopes:** `Optional<Map<String, Map<String, String>>>` — Optional scopes that limit what the token can reach, keyed by scope type. Each value identifies the resource, such as {"catalog": {"id": "catalog_abc"}}. A catalog scope limits the token to reading and checking out from that catalog. Without scopes, the token can use every catalog.
    
</dd>
</dl>

<dl>
<dd>

**userLookup:** `Optional<Map<String, String>>` — Optional key-value pairs that identify the user of your app the token is for, such as {"email": "user@example.com"}. The user must belong to the company named by lookup. Writes made with the token are attributed to this user in the audit log; the token's access is the same either way.
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

## webhooks
<details><summary><code>client.webhooks.listWebhookEvents() -> ListWebhookEventsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().listWebhookEvents(
    ListWebhookEventsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .q("q")
        .webhookId("webhook_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**webhookId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.getWebhookEvent(webhookEventId) -> GetWebhookEventResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().getWebhookEvent("webhook_event_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**webhookEventId:** `String` — webhook_event_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.countWebhookEvents() -> CountWebhookEventsResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().countWebhookEvents(
    CountWebhookEventsRequest
        .builder()
        .ids(
            Arrays.asList("ids")
        )
        .q("q")
        .webhookId("webhook_id")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**ids:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**webhookId:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.listWebhooks() -> ListWebhooksResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().listWebhooks(
    ListWebhooksRequest
        .builder()
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.createWebhook(request) -> CreateWebhookResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().createWebhook(
    CreateWebhookRequestBody
        .builder()
        .name("name")
        .url("url")
        .requestTypes(
            Arrays.asList(WebhookRequestType.SUBSCRIPTION_TRIAL_ENDED)
        )
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**creditTriggerConfigs:** `Optional<List<CreditTriggerConfig>>` 
    
</dd>
</dl>

<dl>
<dd>

**entitlementTriggerConfigs:** `Optional<List<EntitlementTriggerConfig>>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `String` 
    
</dd>
</dl>

<dl>
<dd>

**requestTypes:** `List<WebhookRequestType>` 
    
</dd>
</dl>

<dl>
<dd>

**url:** `String` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.getWebhook(webhookId) -> GetWebhookResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().getWebhook("webhook_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**webhookId:** `String` — webhook_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.updateWebhook(webhookId, request) -> UpdateWebhookResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().updateWebhook(
    "webhook_id",
    UpdateWebhookRequestBody
        .builder()
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**webhookId:** `String` — webhook_id
    
</dd>
</dl>

<dl>
<dd>

**creditTriggerConfigs:** `Optional<List<CreditTriggerConfig>>` 
    
</dd>
</dl>

<dl>
<dd>

**entitlementTriggerConfigs:** `Optional<List<EntitlementTriggerConfig>>` 
    
</dd>
</dl>

<dl>
<dd>

**name:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**requestTypes:** `Optional<List<WebhookRequestType>>` 
    
</dd>
</dl>

<dl>
<dd>

**status:** `Optional<WebhookStatus>` 
    
</dd>
</dl>

<dl>
<dd>

**url:** `Optional<String>` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.deleteWebhook(webhookId) -> DeleteWebhookResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().deleteWebhook("webhook_id");
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**webhookId:** `String` — webhook_id
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.sendTestWebhookAction(webhookId, request) -> SendTestWebhookActionResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().sendTestWebhookAction(
    "webhook_id",
    TestWebhookRequestBody
        .builder()
        .requestType(WebhookRequestType.SUBSCRIPTION_TRIAL_ENDED)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**webhookId:** `String` — webhook_id
    
</dd>
</dl>

<dl>
<dd>

**requestType:** `WebhookRequestType` 
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

<details><summary><code>client.webhooks.countWebhooks() -> CountWebhooksResponse</code></summary>
<dl>
<dd>

#### 🔌 Usage

<dl>
<dd>

<dl>
<dd>

```java
client.webhooks().countWebhooks(
    CountWebhooksRequest
        .builder()
        .q("q")
        .limit(1000000L)
        .offset(1000000L)
        .build()
);
```
</dd>
</dl>
</dd>
</dl>

#### ⚙️ Parameters

<dl>
<dd>

<dl>
<dd>

**q:** `Optional<String>` 
    
</dd>
</dl>

<dl>
<dd>

**limit:** `Optional<Long>` — Page limit (default 100)
    
</dd>
</dl>

<dl>
<dd>

**offset:** `Optional<Long>` — Page offset (default 0)
    
</dd>
</dl>
</dd>
</dl>


</dd>
</dl>
</details>

