.class public final synthetic LT1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/ar/music/app/ArMusicApp;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/ArMusicApp;I)V
    .locals 0

    iput p2, p0, LT1/a;->d:I

    iput-object p1, p0, LT1/a;->e:Lcom/ar/music/app/ArMusicApp;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LT1/a;->e:Lcom/ar/music/app/ArMusicApp;

    iget v1, p0, LT1/a;->d:I

    packed-switch v1, :pswitch_data_0

    sget v1, Lcom/ar/music/app/ArMusicApp;->f:I

    new-instance v1, LI1/a;

    invoke-direct {v1}, LI1/a;-><init>()V

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    const-string v2, "getCacheDir(...)"

    invoke-static {v2, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v0}, LB2/c;->g0(Ljava/io/File;)Ljava/io/File;

    move-result-object v0

    sget-object v2, Lu3/z;->e:Ljava/lang/String;

    invoke-static {v0}, Lu1/c;->i(Ljava/io/File;)Lu3/z;

    move-result-object v0

    iput-object v0, v1, LI1/a;->a:Lu3/z;

    const-wide/16 v2, 0x0

    iput-wide v2, v1, LI1/a;->c:D

    const-wide/32 v2, 0x6000000

    iput-wide v2, v1, LI1/a;->f:J

    invoke-virtual {v1}, LI1/a;->a()LI1/k;

    move-result-object v0

    return-object v0

    :pswitch_0
    sget v1, Lcom/ar/music/app/ArMusicApp;->f:I

    new-instance v1, LN1/a;

    invoke-direct {v1, v0}, LN1/a;-><init>(Landroid/content/Context;)V

    const-wide v2, 0x3fc999999999999aL    # 0.2

    iput-wide v2, v1, LN1/a;->b:D

    invoke-virtual {v1}, LN1/a;->a()LN1/d;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
