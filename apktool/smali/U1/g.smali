.class public final LU1/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final Companion:LU1/f;


# instance fields
.field public final a:Landroid/app/Activity;

.field public final b:Landroid/os/Handler;

.field public final c:Lr2/j;

.field public d:J

.field public e:J

.field public f:J

.field public g:J

.field public h:J

.field public i:J

.field public j:F

.field public k:Z

.field public l:J

.field public m:J

.field public n:LU1/e;

.field public o:LV1/A;

.field public final p:LU1/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LU1/f;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LU1/g;->Companion:LU1/f;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/g;->a:Landroid/app/Activity;

    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p1, p0, LU1/g;->b:Landroid/os/Handler;

    new-instance p1, Lr2/j;

    invoke-direct {p1}, Lr2/f;-><init>()V

    const/16 v0, 0x258

    new-array v0, v0, [Ljava/lang/Object;

    iput-object v0, p1, Lr2/j;->e:[Ljava/lang/Object;

    iput-object p1, p0, LU1/g;->c:Lr2/j;

    const/high16 p1, 0x42700000    # 60.0f

    iput p1, p0, LU1/g;->j:F

    new-instance p1, LU1/d;

    invoke-direct {p1, p0}, LU1/d;-><init>(LU1/g;)V

    iput-object p1, p0, LU1/g;->p:LU1/d;

    return-void
.end method


# virtual methods
.method public final a(JFLU1/b;)V
    .locals 19

    move-object/from16 v1, p0

    iget-wide v2, v1, LU1/g;->d:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-nez v0, :cond_0

    invoke-virtual/range {p0 .. p2}, LU1/g;->b(J)V

    :cond_0
    iget v0, v1, LU1/g;->j:F

    const/high16 v2, 0x41f00000    # 30.0f

    invoke-static {v0, v2}, LE1/b;->y(FF)F

    move-result v0

    const/high16 v2, 0x447a0000    # 1000.0f

    div-float/2addr v2, v0

    iget-wide v3, v1, LU1/g;->f:J

    const-wide/16 v5, 0x1

    add-long/2addr v3, v5

    iput-wide v3, v1, LU1/g;->f:J

    const v0, 0x3f933333    # 1.15f

    mul-float/2addr v0, v2

    cmpl-float v0, p3, v0

    if-lez v0, :cond_1

    iget-wide v3, v1, LU1/g;->g:J

    add-long/2addr v3, v5

    iput-wide v3, v1, LU1/g;->g:J

    :cond_1
    const/high16 v0, 0x40000000    # 2.0f

    mul-float/2addr v2, v0

    cmpl-float v0, p3, v2

    if-lez v0, :cond_2

    iget-wide v2, v1, LU1/g;->h:J

    add-long/2addr v2, v5

    iput-wide v2, v1, LU1/g;->h:J

    :cond_2
    iget-object v2, v1, LU1/g;->c:Lr2/j;

    iget v0, v2, Lr2/j;->f:I

    const/16 v3, 0x258

    if-lt v0, v3, :cond_3

    invoke-virtual {v2}, Lr2/j;->removeFirst()Ljava/lang/Object;

    :cond_3
    invoke-static/range {p3 .. p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v2, v0}, Lr2/j;->addLast(Ljava/lang/Object;)V

    iget-wide v3, v1, LU1/g;->e:J

    sub-long v3, p1, v3

    const-wide v5, 0xee6b2800L

    cmp-long v0, v3, v5

    if-ltz v0, :cond_a

    :try_start_0
    iget-object v0, v1, LU1/g;->a:Landroid/app/Activity;

    invoke-static {v0}, LE0/h;->k(Landroid/app/Activity;)Landroid/view/Display;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/view/Display;->getRefreshRate()F

    move-result v0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_4
    iget v0, v1, LU1/g;->j:F

    :goto_0
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_2
    iget v3, v1, LU1/g;->j:F

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    instance-of v4, v0, Lq2/k;

    if-eqz v4, :cond_5

    move-object v0, v3

    :cond_5
    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iput v0, v1, LU1/g;->j:F

    iget-wide v3, v1, LU1/g;->d:J

    sub-long v3, p1, v3

    long-to-double v3, v3

    const-wide v5, 0x41cdcd6500000000L    # 1.0E9

    div-double/2addr v3, v5

    const-wide v5, 0x3f50624dd2f1a9fcL    # 0.001

    cmpg-double v0, v3, v5

    if-gez v0, :cond_6

    move-wide v3, v5

    :cond_6
    invoke-static {v2}, Lr2/l;->S(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const/4 v5, 0x0

    if-eqz v2, :cond_7

    move v14, v5

    goto :goto_3

    :cond_7
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    int-to-float v2, v2

    const v6, 0x3f733333    # 0.95f

    mul-float/2addr v2, v6

    float-to-int v2, v2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v6

    add-int/lit8 v6, v6, -0x1

    const/4 v7, 0x0

    invoke-static {v2, v7, v6}, LE1/b;->C(III)I

    move-result v2

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    move v14, v2

    :goto_3
    invoke-static {v0}, Lr2/l;->O(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v5

    :cond_8
    move v15, v5

    new-instance v0, LU1/c;

    iget-wide v7, v1, LU1/g;->f:J

    iget-wide v9, v1, LU1/g;->g:J

    iget-wide v11, v1, LU1/g;->h:J

    long-to-double v5, v7

    div-double/2addr v5, v3

    double-to-float v13, v5

    iget v2, v1, LU1/g;->j:F

    double-to-float v3, v3

    move-object v6, v0

    move/from16 v16, v2

    move/from16 v17, v3

    move-object/from16 v18, p4

    invoke-direct/range {v6 .. v18}, LU1/c;-><init>(JJJFFFFFLU1/b;)V

    iget-object v2, v1, LU1/g;->o:LV1/A;

    if-eqz v2, :cond_9

    invoke-virtual {v2, v0}, LV1/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    invoke-virtual/range {p0 .. p2}, LU1/g;->b(J)V

    :cond_a
    return-void
.end method

.method public final b(J)V
    .locals 0

    iput-wide p1, p0, LU1/g;->d:J

    iput-wide p1, p0, LU1/g;->e:J

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LU1/g;->f:J

    iput-wide p1, p0, LU1/g;->g:J

    iput-wide p1, p0, LU1/g;->h:J

    iget-object p1, p0, LU1/g;->c:Lr2/j;

    invoke-virtual {p1}, Lr2/j;->clear()V

    return-void
.end method
