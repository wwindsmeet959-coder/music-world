.class public final LZ/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP0/b;


# instance fields
.field public d:LZ/b;

.field public e:LA/G;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LZ/h;->d:LZ/h;

    iput-object v0, p0, LZ/d;->d:LZ/b;

    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    iget-object v0, p0, LZ/d;->d:LZ/b;

    invoke-interface {v0}, LZ/b;->a()LP0/b;

    move-result-object v0

    invoke-interface {v0}, LP0/b;->a()F

    move-result v0

    return v0
.end method

.method public final c(LD2/c;)LA/G;
    .locals 3

    new-instance v0, LA/G;

    const/16 v1, 0x13

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LA/G;-><init>(IZ)V

    check-cast p1, LE2/m;

    iput-object p1, v0, LA/G;->e:Ljava/lang/Object;

    iput-object v0, p0, LZ/d;->e:LA/G;

    return-object v0
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, LZ/d;->d:LZ/b;

    invoke-interface {v0}, LZ/b;->a()LP0/b;

    move-result-object v0

    invoke-interface {v0}, LP0/b;->p()F

    move-result v0

    return v0
.end method
