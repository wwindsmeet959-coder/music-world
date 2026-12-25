.class public final LN1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:D

.field public final c:Z

.field public final d:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/a;->a:Landroid/content/Context;

    sget-object v0, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    const-wide v0, 0x3fc999999999999aL    # 0.2

    :try_start_0
    const-class v2, Landroid/app/ActivityManager;

    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {p1}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast p1, Landroid/app/ActivityManager;

    invoke-virtual {p1}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_0

    const-wide v0, 0x3fc3333333333333L    # 0.15

    :catch_0
    :cond_0
    iput-wide v0, p0, LN1/a;->b:D

    const/4 p1, 0x1

    iput-boolean p1, p0, LN1/a;->c:Z

    iput-boolean p1, p0, LN1/a;->d:Z

    return-void
.end method


# virtual methods
.method public final a()LN1/d;
    .locals 7

    const/16 v0, 0xd

    const/4 v1, 0x0

    iget-boolean v2, p0, LN1/a;->d:Z

    if-eqz v2, :cond_0

    new-instance v2, LN1/h;

    invoke-direct {v2, v1}, LN1/h;-><init>(I)V

    goto :goto_0

    :cond_0
    new-instance v2, LI0/E;

    const/4 v3, 0x3

    invoke-direct {v2, v3}, LI0/E;-><init>(I)V

    :goto_0
    iget-boolean v3, p0, LN1/a;->c:Z

    if-eqz v3, :cond_4

    iget-wide v3, p0, LN1/a;->b:D

    const-wide/16 v5, 0x0

    cmpl-double v5, v3, v5

    if-lez v5, :cond_2

    iget-object v1, p0, LN1/a;->a:Landroid/content/Context;

    sget-object v5, LS1/e;->a:Landroid/graphics/Bitmap$Config;

    :try_start_0
    const-class v5, Landroid/app/ActivityManager;

    invoke-virtual {v1, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    check-cast v5, Landroid/app/ActivityManager;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    iget v1, v1, Landroid/content/pm/ApplicationInfo;->flags:I

    const/high16 v6, 0x100000

    and-int/2addr v1, v6

    if-eqz v1, :cond_1

    invoke-virtual {v5}, Landroid/app/ActivityManager;->getLargeMemoryClass()I

    move-result v1

    goto :goto_1

    :cond_1
    invoke-virtual {v5}, Landroid/app/ActivityManager;->getMemoryClass()I

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    const/16 v1, 0x100

    :goto_1
    int-to-double v5, v1

    mul-double/2addr v3, v5

    const/16 v1, 0x400

    int-to-double v5, v1

    mul-double/2addr v3, v5

    mul-double/2addr v3, v5

    double-to-int v1, v3

    :cond_2
    if-lez v1, :cond_3

    new-instance v0, LA/A;

    invoke-direct {v0, v1, v2}, LA/A;-><init>(ILN1/j;)V

    goto :goto_3

    :cond_3
    new-instance v1, LA/G;

    invoke-direct {v1, v0, v2}, LA/G;-><init>(ILjava/lang/Object;)V

    :goto_2
    move-object v0, v1

    goto :goto_3

    :cond_4
    new-instance v1, LA/G;

    invoke-direct {v1, v0, v2}, LA/G;-><init>(ILjava/lang/Object;)V

    goto :goto_2

    :goto_3
    new-instance v1, LN1/d;

    invoke-direct {v1, v0, v2}, LN1/d;-><init>(LN1/i;LN1/j;)V

    return-object v1
.end method
