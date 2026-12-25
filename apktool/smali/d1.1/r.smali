.class public abstract Ld1/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Ljava/lang/Object;ILv/B;LR/a;LJ/p;I)V
    .locals 17

    move-object/from16 v0, p0

    move/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v1, p4

    move/from16 v6, p5

    const v2, -0x7beccd10

    invoke-virtual {v1, v2}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v2, v6, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v1, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v6

    goto :goto_1

    :cond_1
    move v2, v6

    :goto_1
    and-int/lit8 v7, v6, 0x30

    if-nez v7, :cond_3

    invoke-virtual {v1, v3}, LJ/p;->e(I)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v7, 0x20

    goto :goto_2

    :cond_2
    const/16 v7, 0x10

    :goto_2
    or-int/2addr v2, v7

    :cond_3
    and-int/lit16 v7, v6, 0x180

    if-nez v7, :cond_5

    invoke-virtual {v1, v4}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    const/16 v7, 0x100

    goto :goto_3

    :cond_4
    const/16 v7, 0x80

    :goto_3
    or-int/2addr v2, v7

    :cond_5
    and-int/lit16 v7, v6, 0xc00

    if-nez v7, :cond_7

    invoke-virtual {v1, v5}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x800

    goto :goto_4

    :cond_6
    const/16 v7, 0x400

    :goto_4
    or-int/2addr v2, v7

    :cond_7
    and-int/lit16 v7, v2, 0x493

    const/16 v8, 0x492

    if-ne v7, v8, :cond_9

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v7

    if-nez v7, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    goto/16 :goto_9

    :cond_9
    :goto_5
    invoke-virtual {v1, v0}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v1, v4}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v8

    or-int/2addr v7, v8

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v8

    sget-object v9, LJ/l;->a:LJ/W;

    if-nez v7, :cond_a

    if-ne v8, v9, :cond_b

    :cond_a
    new-instance v8, Lv/A;

    invoke-direct {v8, v0, v4}, Lv/A;-><init>(Ljava/lang/Object;Lv/B;)V

    invoke-virtual {v1, v8}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_b
    check-cast v8, Lv/A;

    iget-object v7, v8, Lv/A;->c:LJ/g0;

    iget-object v10, v8, Lv/A;->e:LJ/j0;

    iget-object v11, v8, Lv/A;->f:LJ/j0;

    invoke-virtual {v7, v3}, LJ/g0;->i(I)V

    sget-object v7, Ls0/O;->a:LJ/z;

    invoke-virtual {v1, v7}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lv/A;

    invoke-static {}, LT/u;->c()LT/i;

    move-result-object v13

    if-eqz v13, :cond_c

    invoke-virtual {v13}, LT/i;->f()LD2/c;

    move-result-object v15

    goto :goto_6

    :cond_c
    const/4 v15, 0x0

    :goto_6
    invoke-static {v13}, LT/u;->d(LT/i;)LT/i;

    move-result-object v14

    :try_start_0
    invoke-virtual {v11}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v0, v16

    check-cast v0, Lv/A;

    if-eq v12, v0, :cond_f

    invoke-virtual {v11, v12}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, v8, Lv/A;->d:LJ/g0;

    invoke-virtual {v0}, LJ/g0;->f()I

    move-result v0

    if-lez v0, :cond_f

    invoke-virtual {v10}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv/A;

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lv/A;->b()V

    goto :goto_7

    :catchall_0
    move-exception v0

    goto :goto_a

    :cond_d
    :goto_7
    if-eqz v12, :cond_e

    invoke-virtual {v12}, Lv/A;->a()Lv/A;

    goto :goto_8

    :cond_e
    const/4 v12, 0x0

    :goto_8
    invoke-virtual {v10, v12}, LJ/j0;->setValue(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_f
    invoke-static {v13, v14, v15}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    invoke-virtual {v1, v8}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p4 .. p4}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_10

    if-ne v10, v9, :cond_11

    :cond_10
    new-instance v10, Ls0/A;

    const/4 v0, 0x4

    invoke-direct {v10, v0, v8}, Ls0/A;-><init>(ILjava/lang/Object;)V

    invoke-virtual {v1, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_11
    check-cast v10, LD2/c;

    invoke-static {v8, v10, v1}, LJ/d;->c(Ljava/lang/Object;LD2/c;LJ/p;)V

    invoke-virtual {v7, v8}, LJ/z;->a(Ljava/lang/Object;)LJ/q0;

    move-result-object v0

    shr-int/lit8 v2, v2, 0x6

    and-int/lit8 v2, v2, 0x70

    const/16 v7, 0x8

    or-int/2addr v2, v7

    invoke-static {v0, v5, v1, v2}, LJ/d;->a(LJ/q0;LR/a;LJ/p;I)V

    :goto_9
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_12

    new-instance v7, Lv/w;

    move-object v1, v7

    move-object/from16 v2, p0

    move/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move/from16 v6, p5

    invoke-direct/range {v1 .. v6}, Lv/w;-><init>(Ljava/lang/Object;ILv/B;LR/a;I)V

    iput-object v7, v0, LJ/s0;->d:LD2/e;

    :cond_12
    return-void

    :goto_a
    invoke-static {v13, v14, v15}, LT/u;->f(LT/i;LT/i;LD2/c;)V

    throw v0
.end method

.method public static final b(ILjava/lang/StringBuilder;)V
    .locals 2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p0, :cond_1

    const-string v1, "?"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, p0, -0x1

    if-ge v0, v1, :cond_0

    const-string v1, ","

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final c(Lu3/H;)Lu3/C;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lu3/C;

    invoke-direct {v0, p0}, Lu3/C;-><init>(Lu3/H;)V

    return-object v0
.end method

.method public static final d(Lu3/J;)Lu3/D;
    .locals 1

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lu3/D;

    invoke-direct {v0, p0}, Lu3/D;-><init>(Lu3/J;)V

    return-object v0
.end method

.method public static f(Ljava/io/Serializable;)[J
    .locals 4

    instance-of v0, p0, [I

    if-eqz v0, :cond_1

    check-cast p0, [I

    array-length v0, p0

    new-array v0, v0, [J

    const/4 v1, 0x0

    :goto_0
    array-length v2, p0

    if-ge v1, v2, :cond_0

    aget v2, p0, v1

    int-to-long v2, v2

    aput-wide v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    instance-of v0, p0, [J

    if-eqz v0, :cond_2

    check-cast p0, [J

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method public static g(Landroid/content/Context;)Lm1/o;
    .locals 8

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    new-instance v0, Lm1/b;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LI0/E;-><init>(I)V

    goto :goto_0

    :cond_0
    new-instance v0, LI0/E;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, LI0/E;-><init>(I)V

    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    const-string v2, "Package manager required to locate emoji font provider"

    invoke-static {v2, v1}, Lp3/l;->w(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Landroid/content/Intent;

    const-string v3, "androidx.content.action.LOAD_EMOJI_FONT"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->queryIntentContentProviders(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/content/pm/ResolveInfo;

    iget-object v4, v4, Landroid/content/pm/ResolveInfo;->providerInfo:Landroid/content/pm/ProviderInfo;

    if-eqz v4, :cond_1

    iget-object v6, v4, Landroid/content/pm/ProviderInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    if-eqz v6, :cond_1

    iget v6, v6, Landroid/content/pm/ApplicationInfo;->flags:I

    const/4 v7, 0x1

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_1

    goto :goto_1

    :cond_2
    move-object v4, v5

    :goto_1
    if-nez v4, :cond_3

    :goto_2
    move-object v1, v5

    goto :goto_4

    :cond_3
    :try_start_0
    iget-object v2, v4, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    iget-object v4, v4, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v0, v1, v4}, LI0/E;->l(Landroid/content/pm/PackageManager;Ljava/lang/String;)[Landroid/content/pm/Signature;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    array-length v6, v0

    :goto_3
    if-ge v3, v6, :cond_4

    aget-object v7, v0, v3

    invoke-virtual {v7}, Landroid/content/pm/Signature;->toByteArray()[B

    move-result-object v7

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_4
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v1, La1/c;

    const-string v3, "emojicompat-emoji-font"

    invoke-direct {v1, v2, v4, v3, v0}, La1/c;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-exception v0

    const-string v1, "emoji2.text.DefaultEmojiConfig"

    invoke-static {v1, v0}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_2

    :goto_4
    if-nez v1, :cond_5

    goto :goto_5

    :cond_5
    new-instance v5, Lm1/o;

    new-instance v0, Lm1/n;

    invoke-direct {v0, p0, v1}, Lm1/n;-><init>(Landroid/content/Context;La1/c;)V

    invoke-direct {v5, v0}, Lm1/o;-><init>(Lm1/g;)V

    :goto_5
    return-object v5
.end method

.method public static h(Ljava/lang/String;)Lh3/z;
    .locals 2

    const-string v0, "javaName"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, 0x4b88569

    if-eq v0, v1, :cond_1

    const v1, 0x4c38896

    if-eq v0, v1, :cond_0

    packed-switch v0, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    const-string v0, "TLSv1.3"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lh3/z;->e:Lh3/z;

    goto :goto_0

    :pswitch_1
    const-string v0, "TLSv1.2"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lh3/z;->f:Lh3/z;

    goto :goto_0

    :pswitch_2
    const-string v0, "TLSv1.1"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lh3/z;->g:Lh3/z;

    goto :goto_0

    :cond_0
    const-string v0, "TLSv1"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lh3/z;->h:Lh3/z;

    goto :goto_0

    :cond_1
    const-string v0, "SSLv3"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p0, Lh3/z;->i:Lh3/z;

    :goto_0
    return-object p0

    :cond_2
    :goto_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unexpected TLS version: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_data_0
    .packed-switch -0x1dfc3f27
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final j(Ljava/lang/AssertionError;)Z
    .locals 2

    sget-object v0, Lu3/x;->a:Ljava/util/logging/Logger;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    const-string v0, "getsockname failed"

    invoke-static {p0, v0, v1}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    goto :goto_0

    :cond_0
    move p0, v1

    :goto_0
    if-eqz p0, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public static k(Ljava/security/cert/X509Certificate;)Ljava/lang/String;
    .locals 14

    const/4 v0, 0x2

    const/4 v1, 0x1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "sha256/"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lu3/k;->g:Lu3/k;

    invoke-virtual {p0}, Ljava/security/cert/Certificate;->getPublicKey()Ljava/security/PublicKey;

    move-result-object p0

    invoke-interface {p0}, Ljava/security/Key;->getEncoded()[B

    move-result-object p0

    const-string v3, "publicKey.encoded"

    invoke-static {v3, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v3, p0

    array-length v4, p0

    int-to-long v5, v4

    const/4 v4, 0x0

    int-to-long v7, v4

    int-to-long v9, v3

    invoke-static/range {v5 .. v10}, Ld1/d;->f(JJJ)V

    new-instance v5, Lu3/k;

    invoke-static {p0, v4, v3}, Lr2/k;->D([BII)[B

    move-result-object p0

    invoke-direct {v5, p0}, Lu3/k;-><init>([B)V

    const-string p0, "SHA-256"

    invoke-virtual {v5, p0}, Lu3/k;->b(Ljava/lang/String;)Lu3/k;

    move-result-object p0

    sget-object v3, Lu3/a;->a:[B

    const-string v5, "<this>"

    iget-object p0, p0, Lu3/k;->d:[B

    invoke-static {v5, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v5, "map"

    invoke-static {v5, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    array-length v5, p0

    add-int/2addr v5, v0

    div-int/lit8 v5, v5, 0x3

    mul-int/lit8 v5, v5, 0x4

    new-array v5, v5, [B

    array-length v6, p0

    array-length v7, p0

    rem-int/lit8 v7, v7, 0x3

    sub-int/2addr v6, v7

    move v7, v4

    :goto_0
    if-ge v4, v6, :cond_0

    add-int/lit8 v8, v4, 0x1

    aget-byte v9, p0, v4

    add-int/lit8 v10, v4, 0x2

    aget-byte v8, p0, v8

    add-int/lit8 v4, v4, 0x3

    aget-byte v10, p0, v10

    add-int/lit8 v11, v7, 0x1

    and-int/lit16 v12, v9, 0xff

    shr-int/2addr v12, v0

    aget-byte v12, v3, v12

    aput-byte v12, v5, v7

    add-int/lit8 v12, v7, 0x2

    and-int/lit8 v9, v9, 0x3

    shl-int/lit8 v9, v9, 0x4

    and-int/lit16 v13, v8, 0xff

    shr-int/lit8 v13, v13, 0x4

    or-int/2addr v9, v13

    aget-byte v9, v3, v9

    aput-byte v9, v5, v11

    add-int/lit8 v9, v7, 0x3

    and-int/lit8 v8, v8, 0xf

    shl-int/2addr v8, v0

    and-int/lit16 v11, v10, 0xff

    shr-int/lit8 v11, v11, 0x6

    or-int/2addr v8, v11

    aget-byte v8, v3, v8

    aput-byte v8, v5, v12

    add-int/lit8 v7, v7, 0x4

    and-int/lit8 v8, v10, 0x3f

    aget-byte v8, v3, v8

    aput-byte v8, v5, v9

    goto :goto_0

    :cond_0
    array-length v8, p0

    sub-int/2addr v8, v6

    const/16 v6, 0x3d

    if-eq v8, v1, :cond_2

    if-eq v8, v0, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v8, v4, 0x1

    aget-byte v4, p0, v4

    aget-byte p0, p0, v8

    add-int/2addr v1, v7

    and-int/lit16 v8, v4, 0xff

    shr-int/2addr v8, v0

    aget-byte v8, v3, v8

    aput-byte v8, v5, v7

    add-int/lit8 v8, v7, 0x2

    and-int/lit8 v4, v4, 0x3

    shl-int/lit8 v4, v4, 0x4

    and-int/lit16 v9, p0, 0xff

    shr-int/lit8 v9, v9, 0x4

    or-int/2addr v4, v9

    aget-byte v4, v3, v4

    aput-byte v4, v5, v1

    add-int/lit8 v7, v7, 0x3

    and-int/lit8 p0, p0, 0xf

    shl-int/2addr p0, v0

    aget-byte p0, v3, p0

    aput-byte p0, v5, v8

    aput-byte v6, v5, v7

    goto :goto_1

    :cond_2
    aget-byte p0, p0, v4

    add-int/2addr v1, v7

    and-int/lit16 v4, p0, 0xff

    shr-int/2addr v4, v0

    aget-byte v4, v3, v4

    aput-byte v4, v5, v7

    add-int/2addr v0, v7

    and-int/lit8 p0, p0, 0x3

    shl-int/lit8 p0, p0, 0x4

    aget-byte p0, v3, p0

    aput-byte p0, v5, v1

    add-int/lit8 v7, v7, 0x3

    aput-byte v6, v5, v0

    aput-byte v6, v5, v7

    :goto_1
    new-instance p0, Ljava/lang/String;

    sget-object v0, LN2/a;->a:Ljava/nio/charset/Charset;

    invoke-direct {p0, v5, v0}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final l(LV/q;Lr/o0;Lr/T;ZZLr/m;Ls/i;LJ/p;)LV/q;
    .locals 9

    move-object v2, p2

    move-object/from16 v0, p7

    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:LJ/Y0;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    sget-object v3, Lp/p0;->a:LJ/z;

    invoke-virtual {v0, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp/o0;

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    const v5, 0x5e88c4e9

    invoke-virtual {v0, v5}, LJ/p;->V(I)V

    invoke-virtual {v0, v1}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v5

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v5, v6

    invoke-virtual/range {p7 .. p7}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v5, :cond_0

    sget-object v5, LJ/l;->a:LJ/W;

    if-ne v6, v5, :cond_1

    :cond_0
    new-instance v6, Lp/n;

    invoke-direct {v6, v1, v3}, Lp/n;-><init>(Landroid/content/Context;Lp/o0;)V

    invoke-virtual {v0, v6}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1
    check-cast v6, Lp/n;

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    move-object v3, v6

    goto :goto_0

    :cond_2
    const v1, 0x5e8a48e5

    invoke-virtual {v0, v1}, LJ/p;->V(I)V

    invoke-virtual {v0, v4}, LJ/p;->q(Z)V

    sget-object v1, Lp/n0;->f:Lp/n0;

    move-object v3, v1

    :goto_0
    sget-object v1, Lr/T;->d:Lr/T;

    if-ne v2, v1, :cond_3

    sget-object v4, Lp/y;->c:LV/q;

    :goto_1
    move-object v5, p0

    goto :goto_2

    :cond_3
    sget-object v4, Lp/y;->b:LV/q;

    goto :goto_1

    :goto_2
    invoke-interface {p0, v4}, LV/q;->c(LV/q;)LV/q;

    move-result-object v4

    invoke-interface {v3}, Lp/q0;->d()LV/q;

    move-result-object v5

    invoke-interface {v4, v5}, LV/q;->c(LV/q;)LV/q;

    move-result-object v4

    sget-object v5, Lv0/f0;->l:LJ/Y0;

    invoke-virtual {v0, v5}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LP0/k;

    xor-int/lit8 v5, p4, 0x1

    sget-object v6, LP0/k;->e:LP0/k;

    if-ne v0, v6, :cond_4

    if-eq v2, v1, :cond_4

    move v5, p4

    :cond_4
    const/4 v8, 0x0

    move-object v0, v4

    move-object v1, p1

    move-object v2, p2

    move v4, p3

    move-object v6, p5

    move-object v7, p6

    invoke-static/range {v0 .. v8}, Landroidx/compose/foundation/gestures/a;->b(LV/q;Lr/o0;Lr/T;Lp/q0;ZZLr/m;Ls/i;Lr/d;)LV/q;

    move-result-object v0

    return-object v0
.end method

.method public static m(Landroid/view/Window;)V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_0

    invoke-static {p0}, LY0/a;->f(Landroid/view/Window;)V

    goto :goto_0

    :cond_0
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_1

    invoke-static {p0}, LY0/a;->e(Landroid/view/Window;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    or-int/lit16 v0, v0, 0x700

    invoke-virtual {p0, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    :goto_0
    return-void
.end method

.method public static final n(Ljava/net/Socket;)Lu3/c;
    .locals 3

    sget-object v0, Lu3/x;->a:Ljava/util/logging/Logger;

    new-instance v0, Lu3/I;

    invoke-direct {v0, p0}, Lu3/I;-><init>(Ljava/net/Socket;)V

    new-instance v1, Lu3/c;

    invoke-virtual {p0}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object p0

    const-string v2, "getOutputStream(...)"

    invoke-static {v2, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v2, 0x1

    invoke-direct {v1, p0, v0, v2}, Lu3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    new-instance p0, Lu3/c;

    const/4 v2, 0x0

    invoke-direct {p0, v0, v1, v2}, Lu3/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object p0
.end method

.method public static final o(Ljava/io/InputStream;)Lu3/d;
    .locals 2

    sget-object v0, Lu3/x;->a:Ljava/util/logging/Logger;

    const-string v0, "<this>"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lu3/d;

    new-instance v1, Lu3/L;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-direct {v0, p0, v1}, Lu3/d;-><init>(Ljava/io/InputStream;Lu3/L;)V

    return-object v0
.end method

.method public static final p(Ljava/net/Socket;)Lu3/d;
    .locals 3

    sget-object v0, Lu3/x;->a:Ljava/util/logging/Logger;

    new-instance v0, Lu3/I;

    invoke-direct {v0, p0}, Lu3/I;-><init>(Ljava/net/Socket;)V

    new-instance v1, Lu3/d;

    invoke-virtual {p0}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object p0

    const-string v2, "getInputStream(...)"

    invoke-static {v2, p0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {v1, p0, v0}, Lu3/d;-><init>(Ljava/io/InputStream;Lu3/L;)V

    new-instance p0, Lu3/d;

    invoke-direct {p0, v0, v1}, Lu3/d;-><init>(Lu3/I;Lu3/d;)V

    return-object p0
.end method

.method public static final q(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final r(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final s(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public abstract e(Lt0/g;)Z
.end method

.method public abstract i(Lt0/g;)Ljava/lang/Object;
.end method
