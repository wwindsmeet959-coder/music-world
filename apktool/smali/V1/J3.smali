.class public final synthetic LV1/J3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LV1/S2;

.field public final synthetic f:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(LV1/S2;Landroid/content/Context;I)V
    .locals 0

    iput p3, p0, LV1/J3;->d:I

    iput-object p1, p0, LV1/J3;->e:LV1/S2;

    iput-object p2, p0, LV1/J3;->f:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget v0, p0, LV1/J3;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LV1/J3;->f:Landroid/content/Context;

    check-cast p1, Landroid/net/Uri;

    if-eqz p1, :cond_7

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object p1

    if-eqz p1, :cond_1

    sget-object v0, LN2/a;->a:Ljava/nio/charset/Charset;

    new-instance v2, Ljava/io/InputStreamReader;

    invoke-direct {v2, p1, v0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    const/16 p1, 0x2000

    new-instance v0, Ljava/io/BufferedReader;

    invoke-direct {v0, v2, p1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v2, Ljava/io/StringWriter;

    invoke-direct {v2}, Ljava/io/StringWriter;-><init>()V

    new-array p1, p1, [C

    invoke-virtual {v0, p1}, Ljava/io/Reader;->read([C)I

    move-result v3

    :goto_0
    if-ltz v3, :cond_0

    const/4 v4, 0x0

    invoke-virtual {v2, p1, v4, v3}, Ljava/io/Writer;->write([CII)V

    invoke-virtual {v0, p1}, Ljava/io/Reader;->read([C)I

    move-result v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "toString(...)"

    invoke-static {v2, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v0, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_1

    :catchall_1
    move-exception p1

    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :catchall_2
    move-exception v2

    :try_start_4
    invoke-static {v0, p1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_1
    move-object p1, v1

    goto :goto_2

    :goto_1
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    :goto_2
    instance-of v0, p1, Lq2/k;

    if-eqz v0, :cond_2

    move-object p1, v1

    :cond_2
    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, LV1/J3;->e:LV1/S2;

    const-string v2, "warning"

    if-eqz p1, :cond_6

    invoke-static {p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_4

    :cond_3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_5
    iget-object v3, v0, LV1/S2;->j:Le3/c;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lcom/ar/music/app/data/ImportedPayload;->Companion:Lcom/ar/music/app/data/ImportedPayload$Companion;

    invoke-virtual {v4}, Lcom/ar/music/app/data/ImportedPayload$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v4

    invoke-virtual {v3, p1, v4}, Le3/c;->a(Ljava/lang/String;Lkotlinx/serialization/KSerializer;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/ImportedPayload;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    :goto_3
    instance-of v3, p1, Lq2/k;

    if-eqz v3, :cond_4

    move-object p1, v1

    :cond_4
    check-cast p1, Lcom/ar/music/app/data/ImportedPayload;

    if-nez p1, :cond_5

    const-string p1, "That file is not an AR MUSIC library export."

    invoke-virtual {v0, p1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_5
    invoke-static {v0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/x2;

    invoke-direct {v3, p1, v0, v1}, LV1/x2;-><init>(Lcom/ar/music/app/data/ImportedPayload;LV1/S2;Lu2/d;)V

    const/4 p1, 0x3

    invoke-static {v2, v1, v1, v3, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    goto :goto_5

    :cond_6
    :goto_4
    const-string p1, "Could not read that file."

    invoke-virtual {v0, p1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :cond_7
    :goto_5
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :pswitch_0
    iget-object v0, p0, LV1/J3;->e:LV1/S2;

    iget-object v1, p0, LV1/J3;->f:Landroid/content/Context;

    check-cast p1, Landroid/net/Uri;

    if-eqz p1, :cond_c

    :try_start_6
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    if-eqz p1, :cond_8

    :try_start_7
    invoke-virtual {v0}, LV1/S2;->q()Ljava/lang/String;

    move-result-object v1

    sget-object v2, LN2/a;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    const-string v2, "getBytes(...)"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, v1}, Ljava/io/OutputStream;->write([B)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    const/4 v1, 0x0

    :try_start_8
    invoke-static {p1, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto :goto_6

    :catchall_4
    move-exception p1

    goto :goto_7

    :catchall_5
    move-exception v1

    :try_start_9
    throw v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    :catchall_6
    move-exception v2

    :try_start_a
    invoke-static {p1, v1}, Landroid/support/v4/media/session/b;->C(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2

    :cond_8
    :goto_6
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    goto :goto_8

    :goto_7
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object p1

    :goto_8
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v2, p1, Lq2/k;

    if-eqz v2, :cond_9

    move-object p1, v1

    :cond_9
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_a

    const-string v1, "Library exported as JSON"

    goto :goto_9

    :cond_a
    const-string v1, "Could not write the export file."

    :goto_9
    if-eqz p1, :cond_b

    const-string p1, "success"

    goto :goto_a

    :cond_b
    const-string p1, "warning"

    :goto_a
    invoke-virtual {v0, v1, p1}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    :cond_c
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
