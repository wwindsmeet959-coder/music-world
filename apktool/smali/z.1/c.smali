.class public final Lz/c;
.super Lu0/n;
.source "SourceFile"

# interfaces
.implements Lu0/w;
.implements Lu0/k0;
.implements La0/c;


# instance fields
.field public s:LD2/a;

.field public t:Z

.field public final u:Lo0/C;


# direct methods
.method public constructor <init>(LD2/a;)V
    .locals 2

    invoke-direct {p0}, Lu0/n;-><init>()V

    iput-object p1, p0, Lz/c;->s:LD2/a;

    new-instance p1, Lz/b;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lz/b;-><init>(Lz/c;Lu2/d;)V

    sget-object v1, Lo0/w;->a:Lo0/i;

    new-instance v1, Lo0/C;

    invoke-direct {v1, v0, v0, v0, p1}, Lo0/C;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;LD2/e;)V

    invoke-virtual {p0, v1}, Lu0/n;->I0(Lu0/m;)V

    iput-object v1, p0, Lz/c;->u:Lo0/C;

    return-void
.end method


# virtual methods
.method public final Y(La0/s;)V
    .locals 0

    invoke-virtual {p1}, La0/s;->a()Z

    move-result p1

    iput-boolean p1, p0, Lz/c;->t:Z

    return-void
.end method

.method public final e(Ls0/J;Ls0/G;J)Ls0/I;
    .locals 4

    sget v0, Landroidx/compose/foundation/text/handwriting/a;->a:F

    invoke-interface {p1, v0}, LP0/b;->S(F)I

    move-result v0

    sget v1, Landroidx/compose/foundation/text/handwriting/a;->b:F

    invoke-interface {p1, v1}, LP0/b;->S(F)I

    move-result v1

    mul-int/lit8 v2, v1, 0x2

    mul-int/lit8 v3, v0, 0x2

    invoke-static {v2, p3, p4, v3}, Lp3/l;->V(IJI)J

    move-result-wide p3

    invoke-interface {p2, p3, p4}, Ls0/G;->c(J)Ls0/Q;

    move-result-object p2

    iget p3, p2, Ls0/Q;->e:I

    sub-int/2addr p3, v3

    iget p4, p2, Ls0/Q;->d:I

    sub-int/2addr p4, v2

    new-instance v2, Lp/D0;

    const/4 v3, 0x2

    invoke-direct {v2, v1, v0, v3, p2}, Lp/D0;-><init>(IIILjava/lang/Object;)V

    sget-object p2, Lr2/u;->d:Lr2/u;

    invoke-interface {p1, p4, p3, p2, v2}, Ls0/J;->R(IILjava/util/Map;LD2/c;)Ls0/I;

    move-result-object p1

    return-object p1
.end method

.method public final f0()V
    .locals 1

    iget-object v0, p0, Lz/c;->u:Lo0/C;

    invoke-virtual {v0}, Lo0/C;->f0()V

    return-void
.end method

.method public final t0(Lo0/i;Lo0/j;J)V
    .locals 1

    iget-object v0, p0, Lz/c;->u:Lo0/C;

    invoke-virtual {v0, p1, p2, p3, p4}, Lo0/C;->t0(Lo0/i;Lo0/j;J)V

    return-void
.end method
