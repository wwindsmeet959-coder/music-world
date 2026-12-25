.class public final LH1/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LH1/h;


# instance fields
.field public final a:Z

.field public final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LH1/h;

    const/4 v1, 0x0

    invoke-direct {v0, v1, v1}, LH1/h;-><init>(ZI)V

    sput-object v0, LH1/h;->c:LH1/h;

    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LH1/h;->a:Z

    iput p2, p0, LH1/h;->b:I

    return-void
.end method
