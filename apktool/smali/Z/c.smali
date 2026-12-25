.class public final LZ/c;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/b0;
.implements LZ/b;
.implements Lu0/o;


# instance fields
.field public final q:LZ/d;

.field public r:Z

.field public s:LD2/c;


# direct methods
.method public constructor <init>(LZ/d;LD2/c;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, LZ/c;->q:LZ/d;

    iput-object p2, p0, LZ/c;->s:LD2/c;

    iput-object p0, p1, LZ/d;->d:LZ/b;

    return-void
.end method


# virtual methods
.method public final B0()V
    .locals 0

    return-void
.end method

.method public final I0()V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, LZ/c;->r:Z

    iget-object v0, p0, LZ/c;->q:LZ/d;

    const/4 v1, 0x0

    iput-object v1, v0, LZ/d;->e:LA/G;

    invoke-static {p0}, Lu0/f;->n(Lu0/o;)V

    return-void
.end method

.method public final M()V
    .locals 0

    invoke-virtual {p0}, LZ/c;->I0()V

    return-void
.end method

.method public final a()LP0/b;
    .locals 1

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->t:LP0/b;

    return-object v0
.end method

.method public final b()J
    .locals 2

    const/16 v0, 0x80

    invoke-static {p0, v0}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v0

    iget-wide v0, v0, Ls0/Q;->f:J

    invoke-static {v0, v1}, Lp3/d;->R(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(Lu0/F;)V
    .locals 4

    iget-boolean v0, p0, LZ/c;->r:Z

    iget-object v1, p0, LZ/c;->q:LZ/d;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    iput-object v0, v1, LZ/d;->e:LA/G;

    new-instance v2, LC/c0;

    const/4 v3, 0x2

    invoke-direct {v2, p0, v1, v3}, LC/c0;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {p0, v2}, Lu0/f;->s(LV/p;LD2/a;)V

    iget-object v2, v1, LZ/d;->e:LA/G;

    if-eqz v2, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LZ/c;->r:Z

    goto :goto_0

    :cond_0
    const-string p1, "DrawResult not defined, did you forget to call onDraw?"

    invoke-static {p1}, Ld1/r;->s(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iget-object v0, v1, LZ/d;->e:LA/G;

    invoke-static {v0}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v0, v0, LA/G;->e:Ljava/lang/Object;

    check-cast v0, LE2/m;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    invoke-static {p0}, Lu0/f;->v(Lu0/m;)Lu0/D;

    move-result-object v0

    iget-object v0, v0, Lu0/D;->u:LP0/k;

    return-object v0
.end method

.method public final n0()V
    .locals 0

    invoke-virtual {p0}, LZ/c;->I0()V

    return-void
.end method
