.class public final Lp/S;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Lp/W;

.field public e:Ls/f;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lp/W;

.field public h:I


# direct methods
.method public constructor <init>(Lp/W;Lw2/c;)V
    .locals 0

    iput-object p1, p0, Lp/S;->g:Lp/W;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lp/S;->f:Ljava/lang/Object;

    iget p1, p0, Lp/S;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lp/S;->h:I

    iget-object p1, p0, Lp/S;->g:Lp/W;

    invoke-static {p1, p0}, Lp/W;->I0(Lp/W;Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
