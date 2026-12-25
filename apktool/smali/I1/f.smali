.class public final LI1/f;
.super Lu3/o;
.source "SourceFile"


# instance fields
.field public final b:Lu3/v;


# direct methods
.method public constructor <init>(Lu3/v;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI1/f;->b:Lu3/v;

    return-void
.end method


# virtual methods
.method public final b(Lu3/z;)V
    .locals 1

    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1}, Lu3/v;->b(Lu3/z;)V

    return-void
.end method

.method public final c(Lu3/z;)V
    .locals 1

    const-string v0, "path"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1}, Lu3/v;->c(Lu3/z;)V

    return-void
.end method

.method public final f(Lu3/z;)Ljava/util/List;
    .locals 3

    const-string v0, "dir"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1}, Lu3/v;->f(Lu3/z;)Ljava/util/List;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lu3/z;

    const-string v2, "path"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v0}, Lr2/q;->z(Ljava/util/List;)V

    return-object v0
.end method

.method public final h(Lu3/z;)Lu3/n;
    .locals 10

    const-string v0, "path"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1}, Lu3/v;->h(Lu3/z;)Lu3/n;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    iget-object v3, p1, Lu3/n;->c:Lu3/z;

    if-nez v3, :cond_1

    return-object p1

    :cond_1
    iget-object v8, p1, Lu3/n;->h:Ljava/util/Map;

    const-string v0, "extras"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v9, Lu3/n;

    iget-object v6, p1, Lu3/n;->f:Ljava/lang/Long;

    iget-object v7, p1, Lu3/n;->g:Ljava/lang/Long;

    iget-boolean v1, p1, Lu3/n;->a:Z

    iget-boolean v2, p1, Lu3/n;->b:Z

    iget-object v4, p1, Lu3/n;->d:Ljava/lang/Long;

    iget-object v5, p1, Lu3/n;->e:Ljava/lang/Long;

    move-object v0, v9

    invoke-direct/range {v0 .. v8}, Lu3/n;-><init>(ZZLu3/z;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)V

    return-object v9
.end method

.method public final i(Lu3/z;)Lu3/u;
    .locals 1

    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1}, Lu3/v;->i(Lu3/z;)Lu3/u;

    move-result-object p1

    return-object p1
.end method

.method public final j(Lu3/z;)Lu3/H;
    .locals 1

    invoke-virtual {p1}, Lu3/z;->c()Lu3/z;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Lu3/o;->a(Lu3/z;)V

    :cond_0
    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1}, Lu3/v;->j(Lu3/z;)Lu3/H;

    move-result-object p1

    return-object p1
.end method

.method public final k(Lu3/z;)Lu3/J;
    .locals 1

    const-string v0, "file"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1}, Lu3/v;->k(Lu3/z;)Lu3/J;

    move-result-object p1

    return-object p1
.end method

.method public final l(Lu3/z;Lu3/z;)V
    .locals 1

    const-string v0, "source"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "target"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, p1, p2}, Lu3/v;->l(Lu3/z;Lu3/z;)V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-class v1, LI1/f;

    invoke-static {v1}, LE2/x;->a(Ljava/lang/Class;)LE2/f;

    move-result-object v1

    invoke-virtual {v1}, LE2/f;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x28

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, LI1/f;->b:Lu3/v;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
