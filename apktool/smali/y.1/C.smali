.class public final Ly/C;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Ly/b0;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:LJ0/x;

.field public final synthetic i:LJ0/w;

.field public final synthetic j:LJ0/m;

.field public final synthetic k:Ly/J0;

.field public final synthetic l:LC/X;

.field public final synthetic m:LQ2/w;

.field public final synthetic n:Lw/c;


# direct methods
.method public constructor <init>(Ly/b0;ZZLJ0/x;LJ0/w;LJ0/m;Ly/J0;LC/X;LQ2/w;Lw/c;)V
    .locals 0

    iput-object p1, p0, Ly/C;->e:Ly/b0;

    iput-boolean p2, p0, Ly/C;->f:Z

    iput-boolean p3, p0, Ly/C;->g:Z

    iput-object p4, p0, Ly/C;->h:LJ0/x;

    iput-object p5, p0, Ly/C;->i:LJ0/w;

    iput-object p6, p0, Ly/C;->j:LJ0/m;

    iput-object p7, p0, Ly/C;->k:Ly/J0;

    iput-object p8, p0, Ly/C;->l:LC/X;

    iput-object p9, p0, Ly/C;->m:LQ2/w;

    iput-object p10, p0, Ly/C;->n:Lw/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, La0/s;

    iget-object v3, p0, Ly/C;->e:Ly/b0;

    invoke-virtual {v3}, Ly/b0;->b()Z

    move-result v0

    invoke-virtual {p1}, La0/s;->a()Z

    move-result v1

    if-ne v0, v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, La0/s;->a()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, v3, Ly/b0;->f:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ly/b0;->b()Z

    move-result v0

    iget-object v5, p0, Ly/C;->k:Ly/J0;

    iget-object v2, p0, Ly/C;->i:LJ0/w;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Ly/C;->f:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Ly/C;->g:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Ly/C;->j:LJ0/m;

    iget-object v1, p0, Ly/C;->h:LJ0/x;

    invoke-static {v1, v3, v2, v0, v5}, Ly/X;->m(LJ0/x;Ly/b0;LJ0/w;LJ0/m;Ly/J0;)V

    goto :goto_0

    :cond_1
    invoke-static {v3}, Ly/X;->i(Ly/b0;)V

    :goto_0
    invoke-virtual {p1}, La0/s;->a()Z

    move-result v0

    const/4 v7, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Ly/b0;->d()Ly/D0;

    move-result-object v4

    if-eqz v4, :cond_2

    new-instance v8, Ly/B;

    const/4 v6, 0x0

    iget-object v1, p0, Ly/C;->n:Lw/c;

    move-object v0, v8

    invoke-direct/range {v0 .. v6}, Ly/B;-><init>(Lw/c;LJ0/w;Ly/b0;Ly/D0;Ly/J0;Lu2/d;)V

    iget-object v0, p0, Ly/C;->m:LQ2/w;

    const/4 v1, 0x3

    invoke-static {v0, v7, v7, v8, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :cond_2
    invoke-virtual {p1}, La0/s;->a()Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, Ly/C;->l:LC/X;

    invoke-virtual {p1, v7}, LC/X;->e(Lb0/c;)V

    :cond_3
    :goto_1
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
