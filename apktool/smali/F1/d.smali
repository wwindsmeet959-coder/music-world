.class public final synthetic LF1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:LD0/p;


# direct methods
.method public synthetic constructor <init>(LD0/p;I)V
    .locals 0

    iput p2, p0, LF1/d;->d:I

    iput-object p1, p0, LF1/d;->e:LD0/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget v0, p0, LF1/d;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LF1/d;->e:LD0/p;

    sget-object v1, LS1/j;->a:LS1/j;

    iget-object v0, v0, LD0/p;->e:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    monitor-enter v1

    :try_start_0
    sget-object v2, LS1/j;->b:LI1/k;

    if-nez v2, :cond_1

    new-instance v2, LI1/a;

    invoke-direct {v2}, LI1/a;-><init>()V

    sget-object v3, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    invoke-static {v0}, LB2/c;->g0(Ljava/io/File;)Ljava/io/File;

    move-result-object v0

    sget-object v3, Lu3/z;->e:Ljava/lang/String;

    invoke-static {v0}, Lu1/c;->i(Ljava/io/File;)Lu3/z;

    move-result-object v0

    iput-object v0, v2, LI1/a;->a:Lu3/z;

    invoke-virtual {v2}, LI1/a;->a()LI1/k;

    move-result-object v2

    sput-object v2, LS1/j;->b:LI1/k;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "cacheDir == null"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    :goto_0
    monitor-exit v1

    return-object v2

    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :pswitch_0
    new-instance v0, LN1/a;

    iget-object v1, p0, LF1/d;->e:LD0/p;

    iget-object v1, v1, LD0/p;->e:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-direct {v0, v1}, LN1/a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, LN1/a;->a()LN1/d;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
