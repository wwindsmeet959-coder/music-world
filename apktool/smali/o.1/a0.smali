.class public final Lo/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/X0;


# instance fields
.field public final d:Lo/d0;

.field public e:LE2/m;

.field public f:LE2/m;

.field public final synthetic g:Lo/b0;


# direct methods
.method public constructor <init>(Lo/b0;Lo/d0;LD2/c;LD2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo/a0;->g:Lo/b0;

    iput-object p2, p0, Lo/a0;->d:Lo/d0;

    check-cast p3, LE2/m;

    iput-object p3, p0, Lo/a0;->e:LE2/m;

    check-cast p4, LE2/m;

    iput-object p4, p0, Lo/a0;->f:LE2/m;

    return-void
.end method


# virtual methods
.method public final a(Lo/c0;)V
    .locals 4

    iget-object v0, p0, Lo/a0;->f:LE2/m;

    iget-object v1, p1, Lo/c0;->b:Ljava/lang/Object;

    invoke-interface {v0, v1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lo/a0;->g:Lo/b0;

    iget-object v1, v1, Lo/b0;->c:Lo/h0;

    invoke-virtual {v1}, Lo/h0;->g()Z

    move-result v1

    iget-object v2, p0, Lo/a0;->d:Lo/d0;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lo/a0;->f:LE2/m;

    iget-object v3, p1, Lo/c0;->a:Ljava/lang/Object;

    invoke-interface {v1, v3}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iget-object v3, p0, Lo/a0;->e:LE2/m;

    invoke-interface {v3, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo/z;

    invoke-virtual {v2, v1, v0, p1}, Lo/d0;->g(Ljava/lang/Object;Ljava/lang/Object;Lo/z;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lo/a0;->e:LE2/m;

    invoke-interface {v1, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo/z;

    invoke-virtual {v2, v0, p1}, Lo/d0;->h(Ljava/lang/Object;Lo/z;)V

    :goto_0
    return-void
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo/a0;->g:Lo/b0;

    iget-object v0, v0, Lo/b0;->c:Lo/h0;

    invoke-virtual {v0}, Lo/h0;->f()Lo/c0;

    move-result-object v0

    invoke-virtual {p0, v0}, Lo/a0;->a(Lo/c0;)V

    iget-object v0, p0, Lo/a0;->d:Lo/d0;

    iget-object v0, v0, Lo/d0;->k:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
