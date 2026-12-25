.class public final LI1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lu3/z;

.field public final b:Lu3/v;

.field public c:D

.field public final d:J

.field public final e:J

.field public f:J

.field public final g:LX2/d;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lu3/o;->a:Lu3/v;

    iput-object v0, p0, LI1/a;->b:Lu3/v;

    const-wide v0, 0x3f947ae147ae147bL    # 0.02

    iput-wide v0, p0, LI1/a;->c:D

    const-wide/32 v0, 0xa00000

    iput-wide v0, p0, LI1/a;->d:J

    const-wide/32 v0, 0xfa00000

    iput-wide v0, p0, LI1/a;->e:J

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LX2/d;->f:LX2/d;

    iput-object v0, p0, LI1/a;->g:LX2/d;

    return-void
.end method


# virtual methods
.method public final a()LI1/k;
    .locals 12

    iget-object v5, p0, LI1/a;->a:Lu3/z;

    if-eqz v5, :cond_1

    iget-wide v0, p0, LI1/a;->c:D

    const-wide/16 v2, 0x0

    cmpl-double v0, v0, v2

    if-lez v0, :cond_0

    :try_start_0
    invoke-virtual {v5}, Lu3/z;->f()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->mkdir()Z

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Landroid/os/StatFs;

    invoke-direct {v1, v0}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    iget-wide v2, p0, LI1/a;->c:D

    invoke-virtual {v1}, Landroid/os/StatFs;->getBlockCountLong()J

    move-result-wide v6

    long-to-double v6, v6

    mul-double/2addr v2, v6

    invoke-virtual {v1}, Landroid/os/StatFs;->getBlockSizeLong()J

    move-result-wide v0

    long-to-double v0, v0

    mul-double/2addr v2, v0

    double-to-long v6, v2

    iget-wide v8, p0, LI1/a;->d:J

    iget-wide v10, p0, LI1/a;->e:J

    invoke-static/range {v6 .. v11}, LE1/b;->D(JJJ)J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    iget-wide v0, p0, LI1/a;->d:J

    :goto_0
    move-wide v1, v0

    goto :goto_1

    :cond_0
    iget-wide v0, p0, LI1/a;->f:J

    goto :goto_0

    :goto_1
    new-instance v6, LI1/k;

    iget-object v4, p0, LI1/a;->b:Lu3/v;

    iget-object v3, p0, LI1/a;->g:LX2/d;

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LI1/k;-><init>(JLX2/d;Lu3/v;Lu3/z;)V

    return-object v6

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "directory == null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
