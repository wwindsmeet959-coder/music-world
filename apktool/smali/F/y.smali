.class public abstract LF/y;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/l;
.implements Lu0/o;
.implements Lu0/v;


# instance fields
.field public final q:Ls/i;

.field public final r:Z

.field public final s:F

.field public final t:LA/G;

.field public final u:LG/k;

.field public v:LF/F;

.field public w:F

.field public x:J

.field public y:Z

.field public final z:Ll/y;


# direct methods
.method public constructor <init>(Ls/i;ZFLA/G;LG/k;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, LF/y;->q:Ls/i;

    iput-boolean p2, p0, LF/y;->r:Z

    iput p3, p0, LF/y;->s:F

    iput-object p4, p0, LF/y;->t:LA/G;

    iput-object p5, p0, LF/y;->u:LG/k;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LF/y;->x:J

    new-instance p1, Ll/y;

    invoke-direct {p1}, Ll/y;-><init>()V

    iput-object p1, p0, LF/y;->z:Ll/y;

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 4

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v0

    new-instance v1, LF/x;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LF/x;-><init>(LF/y;Lu2/d;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void
.end method

.method public abstract I0(Ls/k;JF)V
.end method

.method public abstract J0(Lu0/F;)V
.end method

.method public final K0(Ls/m;)V
    .locals 3

    instance-of v0, p1, Ls/k;

    if-eqz v0, :cond_0

    check-cast p1, Ls/k;

    iget-wide v0, p0, LF/y;->x:J

    iget v2, p0, LF/y;->w:F

    invoke-virtual {p0, p1, v0, v1, v2}, LF/y;->I0(Ls/k;JF)V

    goto :goto_0

    :cond_0
    instance-of v0, p1, Ls/l;

    if-eqz v0, :cond_1

    check-cast p1, Ls/l;

    iget-object p1, p1, Ls/l;->a:Ls/k;

    invoke-virtual {p0, p1}, LF/y;->L0(Ls/k;)V

    goto :goto_0

    :cond_1
    instance-of v0, p1, Ls/j;

    if-eqz v0, :cond_2

    check-cast p1, Ls/j;

    iget-object p1, p1, Ls/j;->a:Ls/k;

    invoke-virtual {p0, p1}, LF/y;->L0(Ls/k;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public abstract L0(Ls/k;)V
.end method

.method public final d(Lu0/F;)V
    .locals 4

    invoke-virtual {p1}, Lu0/F;->c()V

    iget-object v0, p0, LF/y;->v:LF/F;

    if-eqz v0, :cond_0

    iget v1, p0, LF/y;->w:F

    iget-object v2, p0, LF/y;->t:LA/G;

    invoke-virtual {v2}, LA/G;->p()J

    move-result-wide v2

    invoke-virtual {v0, p1, v1, v2, v3}, LF/F;->b(Lu0/F;FJ)V

    :cond_0
    invoke-virtual {p0, p1}, LF/y;->J0(Lu0/F;)V

    return-void
.end method

.method public final v(J)V
    .locals 4

    const/4 v0, 0x1

    iput-boolean v0, p0, LF/y;->y:Z

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    invoke-static {p1, p2}, Lp3/d;->R(J)J

    move-result-wide p1

    iput-wide p1, p0, LF/y;->x:J

    iget p1, p0, LF/y;->s:F

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p2

    if-eqz p2, :cond_0

    iget-boolean p1, p0, LF/y;->r:Z

    iget-wide v1, p0, LF/y;->x:J

    invoke-static {v0, p1, v1, v2}, LF/q;->a(LP0/b;ZJ)F

    move-result p1

    goto :goto_0

    :cond_0
    invoke-interface {v0, p1}, LP0/b;->E(F)F

    move-result p1

    :goto_0
    iput p1, p0, LF/y;->w:F

    iget-object p1, p0, LF/y;->z:Ll/y;

    iget-object p2, p1, Ll/y;->a:[Ljava/lang/Object;

    iget v0, p1, Ll/y;->b:I

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-ge v2, v0, :cond_1

    aget-object v3, p2, v2

    check-cast v3, Ls/m;

    invoke-virtual {p0, v3}, LF/y;->K0(Ls/m;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    iget-object p2, p1, Ll/y;->a:[Ljava/lang/Object;

    iget v0, p1, Ll/y;->b:I

    invoke-static {p2, v1, v0}, Lr2/k;->F([Ljava/lang/Object;II)V

    iput v1, p1, Ll/y;->b:I

    return-void
.end method

.method public final x0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
