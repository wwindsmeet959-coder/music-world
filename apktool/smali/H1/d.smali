.class public final LH1/d;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:Ljava/lang/Object;

.field public e:LY2/i;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LH1/e;

.field public h:I


# direct methods
.method public constructor <init>(LH1/e;Lw2/c;)V
    .locals 0

    iput-object p1, p0, LH1/d;->g:LH1/e;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LH1/d;->f:Ljava/lang/Object;

    iget p1, p0, LH1/d;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LH1/d;->h:I

    iget-object p1, p0, LH1/d;->g:LH1/e;

    invoke-virtual {p1, p0}, LH1/e;->a(Lw2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
