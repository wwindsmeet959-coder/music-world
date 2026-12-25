.class public final LF0/a;
.super Landroid/text/SegmentFinder;
.source "SourceFile"


# instance fields
.field public final synthetic a:LF0/e;


# direct methods
.method public constructor <init>(LF0/e;)V
    .locals 0

    iput-object p1, p0, LF0/a;->a:LF0/e;

    invoke-direct {p0}, Landroid/text/SegmentFinder;-><init>()V

    return-void
.end method


# virtual methods
.method public final nextEndBoundary(I)I
    .locals 1

    iget-object v0, p0, LF0/a;->a:LF0/e;

    invoke-interface {v0, p1}, LF0/e;->p(I)I

    move-result p1

    return p1
.end method

.method public final nextStartBoundary(I)I
    .locals 1

    iget-object v0, p0, LF0/a;->a:LF0/e;

    invoke-interface {v0, p1}, LF0/e;->D(I)I

    move-result p1

    return p1
.end method

.method public final previousEndBoundary(I)I
    .locals 1

    iget-object v0, p0, LF0/a;->a:LF0/e;

    invoke-interface {v0, p1}, LF0/e;->F(I)I

    move-result p1

    return p1
.end method

.method public final previousStartBoundary(I)I
    .locals 1

    iget-object v0, p0, LF0/a;->a:LF0/e;

    invoke-interface {v0, p1}, LF0/e;->n(I)I

    move-result p1

    return p1
.end method
