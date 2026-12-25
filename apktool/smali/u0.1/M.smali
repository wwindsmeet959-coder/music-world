.class public final Lu0/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP0/b;


# instance fields
.field public final synthetic d:Lu0/N;


# direct methods
.method public constructor <init>(Lu0/N;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu0/M;->d:Lu0/N;

    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    iget-object v0, p0, Lu0/M;->d:Lu0/N;

    invoke-interface {v0}, LP0/b;->a()F

    move-result v0

    return v0
.end method

.method public final p()F
    .locals 1

    iget-object v0, p0, Lu0/M;->d:Lu0/N;

    invoke-interface {v0}, LP0/b;->p()F

    move-result v0

    return v0
.end method
