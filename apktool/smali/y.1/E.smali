.class public final Ly/E;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Ly/b0;

.field public final synthetic f:La0/p;

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic i:LC/X;

.field public final synthetic j:Ly/J0;


# direct methods
.method public constructor <init>(Ly/b0;La0/p;ZZLC/X;Ly/J0;)V
    .locals 0

    iput-object p1, p0, Ly/E;->e:Ly/b0;

    iput-object p2, p0, Ly/E;->f:La0/p;

    iput-boolean p3, p0, Ly/E;->g:Z

    iput-boolean p4, p0, Ly/E;->h:Z

    iput-object p5, p0, Ly/E;->i:LC/X;

    iput-object p6, p0, Ly/E;->j:Ly/J0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lb0/c;

    iget-wide v0, p1, Lb0/c;->a:J

    iget-object p1, p0, Ly/E;->e:Ly/b0;

    invoke-virtual {p1}, Ly/b0;->b()Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, p0, Ly/E;->f:La0/p;

    invoke-virtual {v2}, La0/p;->b()V

    goto :goto_0

    :cond_0
    iget-boolean v2, p0, Ly/E;->g:Z

    if-nez v2, :cond_1

    iget-object v2, p1, Ly/b0;->c:Lv0/I0;

    if-eqz v2, :cond_1

    check-cast v2, Lv0/g0;

    invoke-virtual {v2}, Lv0/g0;->b()V

    :cond_1
    :goto_0
    invoke-virtual {p1}, Ly/b0;->b()Z

    move-result v2

    if-eqz v2, :cond_3

    iget-boolean v2, p0, Ly/E;->h:Z

    if-eqz v2, :cond_3

    invoke-virtual {p1}, Ly/b0;->a()Ly/P;

    move-result-object v2

    sget-object v3, Ly/P;->e:Ly/P;

    if-eq v2, v3, :cond_2

    invoke-virtual {p1}, Ly/b0;->d()Ly/D0;

    move-result-object v2

    if-eqz v2, :cond_3

    const/4 v3, 0x1

    invoke-virtual {v2, v0, v1, v3}, Ly/D0;->b(JZ)I

    move-result v0

    iget-object v1, p0, Ly/E;->j:Ly/J0;

    invoke-virtual {v1, v0}, Ly/J0;->b(I)I

    iget-object v1, p1, Ly/b0;->d:LA/A;

    iget-object v1, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v1, LJ0/w;

    invoke-static {v0, v0}, Lm0/d;->p(II)J

    move-result-wide v2

    const/4 v0, 0x5

    const/4 v4, 0x0

    invoke-static {v1, v4, v2, v3, v0}, LJ0/w;->a(LJ0/w;LD0/g;JI)LJ0/w;

    move-result-object v0

    iget-object v1, p1, Ly/b0;->t:Ly/A;

    invoke-virtual {v1, v0}, Ly/A;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Ly/b0;->a:Ly/l0;

    iget-object v0, v0, Ly/l0;->a:LD0/g;

    iget-object v0, v0, LD0/g;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_3

    sget-object v0, Ly/P;->f:Ly/P;

    iget-object p1, p1, Ly/b0;->k:LJ/j0;

    invoke-virtual {p1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    new-instance p1, Lb0/c;

    invoke-direct {p1, v0, v1}, Lb0/c;-><init>(J)V

    iget-object v0, p0, Ly/E;->i:LC/X;

    invoke-virtual {v0, p1}, LC/X;->e(Lb0/c;)V

    :cond_3
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
