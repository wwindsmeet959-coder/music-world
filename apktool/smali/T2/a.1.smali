.class public final LT2/a;
.super Lw2/c;
.source "SourceFile"


# instance fields
.field public d:LU2/t;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LA/G;

.field public g:I


# direct methods
.method public constructor <init>(LA/G;Lu2/d;)V
    .locals 0

    iput-object p1, p0, LT2/a;->f:LA/G;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LT2/a;->e:Ljava/lang/Object;

    iget p1, p0, LT2/a;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LT2/a;->g:I

    iget-object p1, p0, LT2/a;->f:LA/G;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LA/G;->collect(LT2/g;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
