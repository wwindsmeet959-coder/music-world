.class public final Lm1/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:LI0/E;


# instance fields
.field public final a:Lm1/g;

.field public b:I

.field public final c:Lm1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LI0/E;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, LI0/E;-><init>(I)V

    sput-object v0, Lm1/o;->d:LI0/E;

    return-void
.end method

.method public constructor <init>(Lm1/g;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lm1/o;->b:I

    new-instance v0, Lm1/c;

    invoke-direct {v0}, Lm1/c;-><init>()V

    iput-object v0, p0, Lm1/o;->c:Lm1/c;

    iput-object p1, p0, Lm1/o;->a:Lm1/g;

    return-void
.end method
