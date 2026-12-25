.class public final Lr/w0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Lr/o0;

.field public b:Lp/q0;

.field public c:Lr/m;

.field public d:Lr/T;

.field public e:Z

.field public f:LI0/h;

.field public g:I

.field public h:Lr/X;

.field public final i:Lr/t0;

.field public final j:LA/J;


# direct methods
.method public constructor <init>(Lr/o0;Lp/q0;Lr/m;Lr/T;ZLI0/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr/w0;->a:Lr/o0;

    iput-object p2, p0, Lr/w0;->b:Lp/q0;

    iput-object p3, p0, Lr/w0;->c:Lr/m;

    iput-object p4, p0, Lr/w0;->d:Lr/T;

    iput-boolean p5, p0, Lr/w0;->e:Z

    iput-object p6, p0, Lr/w0;->f:LI0/h;

    const/4 p1, 0x1

    iput p1, p0, Lr/w0;->g:I

    sget-object p1, Landroidx/compose/foundation/gestures/a;->a:Lr/a0;

    iput-object p1, p0, Lr/w0;->h:Lr/X;

    new-instance p1, Lr/t0;

    invoke-direct {p1, p0}, Lr/t0;-><init>(Lr/w0;)V

    iput-object p1, p0, Lr/w0;->i:Lr/t0;

    new-instance p1, LA/J;

    const/16 p2, 0x1b

    invoke-direct {p1, p2, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lr/w0;->j:LA/J;

    return-void
.end method

.method public static final a(Lr/w0;Lr/X;JI)J
    .locals 15

    move-object v0, p0

    move-wide/from16 v1, p2

    iget-object v3, v0, Lr/w0;->f:LI0/h;

    iget-object v3, v3, LI0/h;->e:Ljava/lang/Object;

    check-cast v3, Ln0/e;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    iget-boolean v5, v3, LV/p;->p:Z

    if-eqz v5, :cond_0

    invoke-static {v3}, Lu0/f;->k(Lu0/p0;)Lu0/p0;

    move-result-object v3

    check-cast v3, Ln0/e;

    goto :goto_0

    :cond_0
    move-object v3, v4

    :goto_0
    const-wide/16 v5, 0x0

    move/from16 v12, p4

    if-eqz v3, :cond_1

    invoke-virtual {v3, v12, v1, v2}, Ln0/e;->M0(IJ)J

    move-result-wide v7

    move-wide v13, v7

    goto :goto_1

    :cond_1
    move-wide v13, v5

    :goto_1
    invoke-static {v1, v2, v13, v14}, Lb0/c;->g(JJ)J

    move-result-wide v1

    iget-object v3, v0, Lr/w0;->d:Lr/T;

    sget-object v7, Lr/T;->e:Lr/T;

    const/4 v8, 0x0

    if-ne v3, v7, :cond_2

    const/4 v3, 0x1

    :goto_2
    invoke-static {v3, v1, v2, v8}, Lb0/c;->a(IJF)J

    move-result-wide v7

    goto :goto_3

    :cond_2
    const/4 v3, 0x2

    goto :goto_2

    :goto_3
    invoke-virtual {p0, v7, v8}, Lr/w0;->d(J)J

    move-result-wide v7

    invoke-virtual {p0, v7, v8}, Lr/w0;->f(J)F

    move-result v3

    move-object/from16 v7, p1

    invoke-interface {v7, v3}, Lr/X;->a(F)F

    move-result v3

    invoke-virtual {p0, v3}, Lr/w0;->g(F)J

    move-result-wide v7

    invoke-virtual {p0, v7, v8}, Lr/w0;->d(J)J

    move-result-wide v10

    invoke-static {v1, v2, v10, v11}, Lb0/c;->g(JJ)J

    move-result-wide v1

    iget-object v0, v0, Lr/w0;->f:LI0/h;

    iget-object v0, v0, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, Ln0/e;

    if-eqz v0, :cond_3

    iget-boolean v3, v0, LV/p;->p:Z

    if-eqz v3, :cond_3

    invoke-static {v0}, Lu0/f;->k(Lu0/p0;)Lu0/p0;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Ln0/e;

    :cond_3
    move-object v7, v4

    if-eqz v7, :cond_4

    move-wide v8, v10

    move-wide v3, v10

    move-wide v10, v1

    move/from16 v12, p4

    invoke-virtual/range {v7 .. v12}, Ln0/e;->K0(JJI)J

    move-result-wide v5

    goto :goto_4

    :cond_4
    move-wide v3, v10

    :goto_4
    invoke-static {v13, v14, v3, v4}, Lb0/c;->h(JJ)J

    move-result-wide v0

    invoke-static {v0, v1, v5, v6}, Lb0/c;->h(JJ)J

    move-result-wide v0

    return-wide v0
.end method


# virtual methods
.method public final b(JLw2/c;)Ljava/lang/Object;
    .locals 11

    instance-of v0, p3, Lr/q0;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Lr/q0;

    iget v1, v0, Lr/q0;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lr/q0;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lr/q0;

    invoke-direct {v0, p0, p3}, Lr/q0;-><init>(Lr/w0;Lw2/c;)V

    :goto_0
    iget-object p3, v0, Lr/q0;->e:Ljava/lang/Object;

    sget-object v1, Lv2/a;->d:Lv2/a;

    iget v2, v0, Lr/q0;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Lr/q0;->d:LE2/v;

    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p3}, Lq2/a;->e(Ljava/lang/Object;)V

    new-instance p3, LE2/v;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p3, LE2/v;->d:J

    sget-object v2, Lp/j0;->d:Lp/j0;

    new-instance v10, Lr/s0;

    const/4 v9, 0x0

    move-object v4, v10

    move-object v5, p0

    move-object v6, p3

    move-wide v7, p1

    invoke-direct/range {v4 .. v9}, Lr/s0;-><init>(Lr/w0;LE2/v;JLu2/d;)V

    iput-object p3, v0, Lr/q0;->d:LE2/v;

    iput v3, v0, Lr/q0;->g:I

    invoke-virtual {p0, v2, v10, v0}, Lr/w0;->e(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p1, p3

    :goto_1
    iget-wide p1, p1, LE2/v;->d:J

    new-instance p3, LP0/o;

    invoke-direct {p3, p1, p2}, LP0/o;-><init>(J)V

    return-object p3
.end method

.method public final c(F)F
    .locals 1

    iget-boolean v0, p0, Lr/w0;->e:Z

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    int-to-float v0, v0

    mul-float/2addr p1, v0

    :cond_0
    return p1
.end method

.method public final d(J)J
    .locals 1

    iget-boolean v0, p0, Lr/w0;->e:Z

    if-eqz v0, :cond_0

    const/high16 v0, -0x40800000    # -1.0f

    invoke-static {v0, p1, p2}, Lb0/c;->i(FJ)J

    move-result-wide p1

    :cond_0
    return-wide p1
.end method

.method public final e(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lr/w0;->a:Lr/o0;

    new-instance v1, Lr/v0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p2, v2}, Lr/v0;-><init>(Lr/w0;LD2/e;Lu2/d;)V

    invoke-interface {v0, p1, v1, p3}, Lr/o0;->b(Lp/j0;LD2/e;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    sget-object p2, Lv2/a;->d:Lv2/a;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final f(J)F
    .locals 2

    iget-object v0, p0, Lr/w0;->d:Lr/T;

    sget-object v1, Lr/T;->e:Lr/T;

    if-ne v0, v1, :cond_0

    invoke-static {p1, p2}, Lb0/c;->d(J)F

    move-result p1

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Lb0/c;->e(J)F

    move-result p1

    :goto_0
    return p1
.end method

.method public final g(F)J
    .locals 3

    const/4 v0, 0x0

    cmpg-float v1, p1, v0

    if-nez v1, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lr/w0;->d:Lr/T;

    sget-object v2, Lr/T;->e:Lr/T;

    if-ne v1, v2, :cond_1

    invoke-static {p1, v0}, La/a;->P(FF)J

    move-result-wide v0

    goto :goto_0

    :cond_1
    invoke-static {v0, p1}, La/a;->P(FF)J

    move-result-wide v0

    :goto_0
    return-wide v0
.end method
