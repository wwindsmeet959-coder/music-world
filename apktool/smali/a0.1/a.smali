.class public final La0/a;
.super LV/p;
.source "SourceFile"

# interfaces
.implements La0/c;


# instance fields
.field public q:LD2/c;

.field public r:La0/s;


# virtual methods
.method public final Y(La0/s;)V
    .locals 1

    iget-object v0, p0, La0/a;->r:La0/s;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, La0/a;->r:La0/s;

    iget-object v0, p0, La0/a;->q:LD2/c;

    invoke-interface {v0, p1}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
