.class public final La0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQ2/a0;

.field public final b:La0/e;

.field public final c:Ll/D;

.field public final d:Ll/D;

.field public final e:Ll/D;

.field public final f:Ll/D;


# direct methods
.method public constructor <init>(LQ2/a0;La0/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La0/f;->a:LQ2/a0;

    iput-object p2, p0, La0/f;->b:La0/e;

    sget p1, Ll/H;->a:I

    new-instance p1, Ll/D;

    invoke-direct {p1}, Ll/D;-><init>()V

    iput-object p1, p0, La0/f;->c:Ll/D;

    new-instance p1, Ll/D;

    invoke-direct {p1}, Ll/D;-><init>()V

    iput-object p1, p0, La0/f;->d:Ll/D;

    new-instance p1, Ll/D;

    invoke-direct {p1}, Ll/D;-><init>()V

    iput-object p1, p0, La0/f;->e:Ll/D;

    new-instance p1, Ll/D;

    invoke-direct {p1}, Ll/D;-><init>()V

    iput-object p1, p0, La0/f;->f:Ll/D;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    iget-object v0, p0, La0/f;->c:Ll/D;

    invoke-virtual {v0}, Ll/D;->h()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, La0/f;->e:Ll/D;

    invoke-virtual {v0}, Ll/D;->h()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, La0/f;->d:Ll/D;

    invoke-virtual {v0}, Ll/D;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public final b(Ll/D;Ljava/lang/Object;)V
    .locals 8

    invoke-virtual {p1, p2}, Ll/D;->a(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, La0/f;->c:Ll/D;

    iget p1, p1, Ll/D;->d:I

    iget-object p2, p0, La0/f;->d:Ll/D;

    iget p2, p2, Ll/D;->d:I

    add-int/2addr p1, p2

    iget-object p2, p0, La0/f;->e:Ll/D;

    iget p2, p2, Ll/D;->d:I

    add-int/2addr p1, p2

    const/4 p2, 0x1

    if-ne p1, p2, :cond_0

    new-instance p1, La0/e;

    const-class v3, La0/f;

    const-string v4, "invalidateNodes"

    const/4 v1, 0x0

    const-string v5, "invalidateNodes()V"

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v0, p1

    move-object v2, p0

    invoke-direct/range {v0 .. v7}, La0/e;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    iget-object p2, p0, La0/f;->a:LQ2/a0;

    invoke-virtual {p2, p1}, LQ2/a0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method
