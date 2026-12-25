.class public final Ls0/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls0/I;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/Map;

.field public final synthetic d:Ls0/x;

.field public final synthetic e:Ls0/D;

.field public final synthetic f:LD2/c;


# direct methods
.method public constructor <init>(IILjava/util/Map;Ls0/x;Ls0/D;LD2/c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Ls0/w;->a:I

    iput p2, p0, Ls0/w;->b:I

    iput-object p3, p0, Ls0/w;->c:Ljava/util/Map;

    iput-object p4, p0, Ls0/w;->d:Ls0/x;

    iput-object p5, p0, Ls0/w;->e:Ls0/D;

    iput-object p6, p0, Ls0/w;->f:LD2/c;

    return-void
.end method


# virtual methods
.method public final d()I
    .locals 1

    iget v0, p0, Ls0/w;->b:I

    return v0
.end method

.method public final k()I
    .locals 1

    iget v0, p0, Ls0/w;->a:I

    return v0
.end method

.method public final l()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Ls0/w;->c:Ljava/util/Map;

    return-object v0
.end method

.method public final m()V
    .locals 3

    iget-object v0, p0, Ls0/w;->d:Ls0/x;

    invoke-virtual {v0}, Ls0/x;->w()Z

    move-result v0

    iget-object v1, p0, Ls0/w;->f:LD2/c;

    iget-object v2, p0, Ls0/w;->e:Ls0/D;

    if-eqz v0, :cond_0

    iget-object v0, v2, Ls0/D;->d:Lu0/D;

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    iget-object v0, v0, Lu0/t;->N:Lu0/s;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lu0/N;->l:Ls0/E;

    invoke-interface {v1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    iget-object v0, v2, Ls0/D;->d:Lu0/D;

    iget-object v0, v0, Lu0/D;->y:LJ/t;

    iget-object v0, v0, LJ/t;->c:Ljava/lang/Object;

    check-cast v0, Lu0/t;

    iget-object v0, v0, Lu0/N;->l:Ls0/E;

    invoke-interface {v1, v0}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final n()LD2/c;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
