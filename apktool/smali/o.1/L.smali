.class public final Lo/L;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ll/s;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ll/k;->a:Ll/s;

    new-instance v0, Ll/s;

    invoke-direct {v0}, Ll/s;-><init>()V

    iput-object v0, p0, Lo/L;->a:Ll/s;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Float;I)V
    .locals 2

    new-instance v0, Lo/K;

    sget-object v1, Lo/y;->c:Landroidx/media3/extractor/metadata/id3/a;

    invoke-direct {v0, p1, v1}, Lo/K;-><init>(Ljava/lang/Float;Lo/x;)V

    const/4 p1, 0x0

    iput p1, v0, Lo/K;->c:I

    iget-object p1, p0, Lo/L;->a:Ll/s;

    invoke-virtual {p1, p2, v0}, Ll/s;->i(ILjava/lang/Object;)V

    return-void
.end method
